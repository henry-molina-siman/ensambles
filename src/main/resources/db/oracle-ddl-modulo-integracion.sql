-- ============================================================
-- Módulo de Integración de Servicios de Ensamble
-- DDL Oracle — Borrador de prototipo
-- ============================================================
-- Modelo: cada sub-orden (externorderkey + sku) es la unidad atómica.
-- Un externorderkey puede tener N sub-órdenes (pedido multi-ítem).
-- ============================================================

-- ----------------------------------------------------------
-- Tabla principal: sub-órdenes (la "partición" externorderkey
-- vive implícita como la columna, no como tabla separada —
-- no necesita identidad propia, solo agrupa).
-- ----------------------------------------------------------
CREATE TABLE SOLICITUD_ENSAMBLE (
    ID                  NUMBER(19)      GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    EXTERNORDERKEY      VARCHAR2(32)    NOT NULL,
    SKU                 VARCHAR2(50)    NOT NULL,
    FLUJO               VARCHAR2(10)    NOT NULL,
    -- Estado interno del módulo (no confundir con TRACKING_STATUS del partner)
    ESTADO_INTERNO      VARCHAR2(20)    DEFAULT 'RECIBIDA' NOT NULL,
    -- Estado de negocio, espejo del enum del contrato del partner
    TRACKING_STATUS     VARCHAR2(15)    DEFAULT 'creada' NOT NULL,
    -- Payload tal como llegó del origen (auditoría / replay), en lenguaje Siman
    PAYLOAD_ORIGEN      CLOB            NOT NULL,
    -- Último payload generado en formato del partner (lo que se subió o se subiría)
    PAYLOAD_PARTNER     CLOB,
    -- Nombre del archivo generado para el partner (ver convención en sección de archivos)
    NOMBRE_ARCHIVO      VARCHAR2(120),
    FECHA_CREACION      TIMESTAMP WITH TIME ZONE DEFAULT SYSTIMESTAMP NOT NULL,
    FECHA_ACTUALIZACION TIMESTAMP WITH TIME ZONE DEFAULT SYSTIMESTAMP NOT NULL,
    -- Fechas de negocio (espejo de tracking_order_time / dispatch / delivery del contrato)
    FECHA_ORDEN         TIMESTAMP WITH TIME ZONE,
    FECHA_DESPACHO_PLAN TIMESTAMP WITH TIME ZONE,
    FECHA_ENTREGA_PLAN  TIMESTAMP WITH TIME ZONE,
    FECHA_DESPACHO_REAL TIMESTAMP WITH TIME ZONE,
    FECHA_ENTREGA_REAL  TIMESTAMP WITH TIME ZONE,

    CONSTRAINT UQ_SOLICITUD_EXTKEY_SKU UNIQUE (EXTERNORDERKEY, SKU),

    CONSTRAINT CK_SOLICITUD_FLUJO CHECK (FLUJO IN ('ASSE','ENSA','CARM','TARM','DARM')),

    CONSTRAINT CK_SOLICITUD_ESTADO_INT CHECK (ESTADO_INTERNO IN (
        'RECIBIDA', 'EN_PROCESO', 'ENVIADA_PARTNER',
        'ACEPTADA_PARTNER', 'RECHAZADA_PARTNER'
    )),

    -- tracking_status del contrato de Solution One. 'retornada' se deja
    -- en el enum por compatibilidad con el contrato, pero no hay flujo
    -- de negocio que lo dispare en Fase 1 (cancelación/reprogramación
    -- fuera de alcance).
    CONSTRAINT CK_SOLICITUD_TRACKING CHECK (TRACKING_STATUS IN (
        'creada', 'alistada', 'despachada', 'entregada', 'retornada'
    )),

    -- Oracle 12c+: valida que las columnas CLOB contengan JSON bien formado
    CONSTRAINT CK_PAYLOAD_ORIGEN_JSON  CHECK (PAYLOAD_ORIGEN IS JSON),
    CONSTRAINT CK_PAYLOAD_PARTNER_JSON CHECK (PAYLOAD_PARTNER IS JSON)
);

COMMENT ON TABLE SOLICITUD_ENSAMBLE IS
    'Sub-orden única (externorderkey + sku). Unidad atómica del Módulo de Integración.';
COMMENT ON COLUMN SOLICITUD_ENSAMBLE.EXTERNORDERKEY IS
    'ID de orden en sistema de origen (Siman) — llave de partición y parte de la llave de idempotencia';
COMMENT ON COLUMN SOLICITUD_ENSAMBLE.ESTADO_INTERNO IS
    'Estado del ciclo de vida dentro del módulo, independiente del tracking_status de negocio';
COMMENT ON COLUMN SOLICITUD_ENSAMBLE.PAYLOAD_PARTNER IS
    'Adapter-specific. Hoy: formato Solution One/UnoGroup. Si cambia el partner, esta columna refleja el nuevo formato sin requerir cambio de esquema.';

-- Índice de búsqueda por partición (fan-out de updates sin sku)
CREATE INDEX IX_SOLICITUD_EXTERNORDERKEY ON SOLICITUD_ENSAMBLE (EXTERNORDERKEY);

-- Índice de soporte/monitoreo: solicitudes pendientes de envío o en error
CREATE INDEX IX_SOLICITUD_ESTADO ON SOLICITUD_ENSAMBLE (ESTADO_INTERNO);


-- ----------------------------------------------------------
-- Tabla de historial: auditoría de cada transición de estado.
-- Útil para depurar inconsistencias del contrato del partner
-- y para responder "¿qué pasó con esta orden?" sin depender
-- solo del estado actual.
-- ----------------------------------------------------------
CREATE TABLE SOLICITUD_HISTORIAL (
    ID                  NUMBER(19)   GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    SOLICITUD_ID        NUMBER(19)   NOT NULL,
    ESTADO_INTERNO_ANT  VARCHAR2(20),
    ESTADO_INTERNO_NVO  VARCHAR2(20) NOT NULL,
    TRACKING_STATUS_ANT VARCHAR2(15),
    TRACKING_STATUS_NVO VARCHAR2(15),
    EVENTO              VARCHAR2(50) NOT NULL,  -- ej: 'CREATE_RECIBIDO', 'UPDATE_DESPACHO', 'SUBIDA_OK', 'SUBIDA_ERROR_500'
    DETALLE              VARCHAR2(500),
    FECHA_EVENTO        TIMESTAMP WITH TIME ZONE DEFAULT SYSTIMESTAMP NOT NULL,

    CONSTRAINT FK_HISTORIAL_SOLICITUD FOREIGN KEY (SOLICITUD_ID)
        REFERENCES SOLICITUD_ENSAMBLE (ID)
);

CREATE INDEX IX_HISTORIAL_SOLICITUD ON SOLICITUD_HISTORIAL (SOLICITUD_ID);


-- ----------------------------------------------------------
-- Tabla de cola de reintentos hacia el partner.
-- Refleja la política de reintentos documentada en PTI-IRRIS-16
-- (backoff exponencial para 500, una vez para 401, sin
-- reintento automático para 400/403/413).
-- ----------------------------------------------------------
CREATE TABLE SOLICITUD_REINTENTO (
    ID                  NUMBER(19)   GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    SOLICITUD_ID        NUMBER(19)   NOT NULL,
    INTENTO_NUM         NUMBER(2)    DEFAULT 1 NOT NULL,
    ULTIMO_CODIGO_HTTP  NUMBER(3),
    ULTIMO_ERROR        VARCHAR2(500),
    PROXIMO_INTENTO     TIMESTAMP WITH TIME ZONE,
    AGOTADO             CHAR(1)      DEFAULT 'N' CHECK (AGOTADO IN ('S','N')),
    FECHA_CREACION      TIMESTAMP WITH TIME ZONE DEFAULT SYSTIMESTAMP NOT NULL,

    CONSTRAINT FK_REINTENTO_SOLICITUD FOREIGN KEY (SOLICITUD_ID)
        REFERENCES SOLICITUD_ENSAMBLE (ID),

    CONSTRAINT CK_REINTENTO_MAX_INTENTOS CHECK (INTENTO_NUM <= 5)
);

COMMENT ON TABLE SOLICITUD_REINTENTO IS
    'Cola de reintentos para subidas fallidas a Solution One. Máx. 5 intentos (backoff 1s,2s,4s,8s,16s) según PTI-IRRIS-16.';


-- ----------------------------------------------------------
-- Trigger: mantener FECHA_ACTUALIZACION sincronizada
-- ----------------------------------------------------------
CREATE OR REPLACE TRIGGER TRG_SOLICITUD_UPD
    BEFORE UPDATE ON SOLICITUD_ENSAMBLE
    FOR EACH ROW
BEGIN
    :NEW.FECHA_ACTUALIZACION := SYSTIMESTAMP;
END;
/


-- ============================================================
-- Notas de diseño para el equipo de implementación:
--
-- 1. UQ_SOLICITUD_EXTKEY_SKU es la llave de idempotencia de creación
--    (sección 6 del documento de diseño). Un INSERT duplicado debe
--    capturarse como violación de constraint y traducirse a 409.
--
-- 2. Las columnas PAYLOAD_ORIGEN / PAYLOAD_PARTNER usan CLOB con
--    constraint IS JSON en lugar de Oracle's native JSON type para
--    máxima compatibilidad de versión (21c+ tiene tipo JSON nativo,
--    pero no asumimos qué versión de Oracle estará disponible).
--    Si se confirma Oracle 21c o superior, se puede migrar a JSON
--    nativo para mejor indexación/consulta.
--
-- 3. PROXIMO_INTENTO + AGOTADO permiten que un job programado
--    (Spring @Scheduled) busque candidatos a reintento sin tabla
--    de cola externa (RabbitMQ/SQS) en el prototipo — para
--    producción, evaluar si conviene una cola real dado el volumen.
--
-- 4. Pendiente de definir antes de Fase 1 final: TTL/purga de
--    SOLICITUD_HISTORIAL y SOLICITUD_REINTENTO (no definido aún
--    como requerimiento de retención de datos).
-- ============================================================
