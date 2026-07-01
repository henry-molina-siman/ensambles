# Paquete de Contexto — Módulo de Integración de Servicios de Ensamble

**Proyecto:** HUENSA-001 — Integración de Pedidos que Requieren Ensamble
**Propósito de este documento:** consolidar en un solo lugar todo el contexto de diseño y
arquitectura necesario para iniciar la implementación asistida (Claude Code) del Módulo de
Integración. Es la fuente de verdad de entrada para la sesión de desarrollo.

**Cómo usar este documento:** las 6 secciones siguen un orden de lectura recomendado —
de la decisión de negocio/arquitectura más alta (sección 1) al detalle de implementación
más concreto (secciones 3-5), cerrando con un resumen de pendientes (sección 6). El código
de cada artefacto (OpenAPI, DDL, YAML) se incluye tal cual, sin reescribir, para que sea
directamente utilizable como archivo fuente del proyecto.

---

## Índice

1. [Borrador de Diseño — decisiones de arquitectura y alcance](#1-borrador-de-diseño)
2. [Arquitectura Técnica — capas, paquetes, convenciones de código](#2-arquitectura-técnica)
3. [Especificación OpenAPI 3.0 — contrato de la API de entrada](#3-especificación-openapi)
4. [DDL de Oracle — modelo de persistencia](#4-ddl-de-oracle)
5. [application.yml — configuración Spring Boot por perfil](#5-applicationyml)
6. [Resumen de pendientes que afectan la implementación](#6-resumen-de-pendientes)

---

# 1. Borrador de Diseño

**Proyecto:** HUENSA-001 — Integración de Pedidos que Requieren Ensamble
**Estado:** Borrador inicial, sujeto a validación de los supuestos y preguntas abiertas listados al final.

---

## 1. Objetivo

Diseñar un componente intermedio entre los orígenes de Siman y el partner de servicios de ensamble (hoy: UnoGroup/Solution One), que actúe como **capa anti-corrupción**: ninguno de los dos extremos (Infor WMS, Solution One) es código propio de Siman, por lo que la lógica de traducción y las reglas de negocio comunes no deben vivir dentro de ninguno de ellos.

**Principio de diseño central:** el módulo protege a Siman en ambas direcciones — de cambios del vendor WMS, y del partner de ensamble. UnoGroup es una relación laboral nueva; si resulta ser un mal aliado, Siman debe poder reemplazarlo sin afectar los orígenes ni el contrato de la API.

## 2. Nombre del módulo

**Módulo de Integración de Servicios de Ensamble** — el nombre no hace referencia a UnoGroup ni a Solution One deliberadamente: el módulo es de Siman, no del partner. Si el partner cambia, el nombre sigue siendo válido.

## 3. Alcance — Fase 1

**Incluido:**
- Dos orígenes: **Infor WMS** y **App de Guías Manuales** (esta última incorporando el nuevo formulario de Armado/Desarmado TARM/DARM).
- Generación de archivos JSON de creación y actualización según el contrato de Solution One (PTI-IRRIS-16).
- Gestión de estado interno, idempotencia y reintentos de subida.

**Explícitamente fuera de alcance (confirmado por negocio):**
- Cancelación de órdenes.
- Reprogramación de fechas.
- Confirmación de cierre de ciclo (servicio completado/terminado) desde UnoGroup.

*(Detalle y preguntas residuales de estas exclusiones: ver `Preguntas_de_Negocio_HUENSA-001.md`, secciones 2 y 3.)*

## 4. Arquitectura general

```
WMS ──(mecanismo a confirmar)──┐
                                 ├──▶ Módulo de Integración de Servicios de Ensamble ──▶ Partner (hoy: UnoGroup/Solution One)
App de Guías (+ Formulario) ───┘
```

| Componente | Rol | Tipo |
|---|---|---|
| Infor WMS | Detecta ítems con ensamble (ASSE/ENSA), emite señal de orden | Origen, SaaS vendor |
| App de Guías Manuales | Genera señales CARM (guía) y TARM/DARM (formulario nuevo) | Origen, desarrollo interno |
| **Módulo de Integración de Servicios de Ensamble** | Traduce, gestiona estado/idempotencia, sube archivo, reintentos | **Nuevo — este diseño** |
| Solution One (UnoGroup) | Recibe archivo (upload autenticado), valida JSON de forma asíncrona | Destino externo, partner actual |

*(Diagrama completo: `HUENSA-001_Arquitectura_Simple.mermaid`)*

### 4.1 Estructura interna del módulo — capas

El módulo se organiza en 3 capas explícitamente separadas para que el partner sea intercambiable:

```
┌─────────────────────────────────────────────────┐
│            API de entrada (pública)              │
│   Contrato en lenguaje de Siman — estable        │
│   /v1/{origen}/{flujo}/{external_reference}      │
├─────────────────────────────────────────────────┤
│         Lógica de negocio (interna)              │
│   Idempotencia · Estado · Fan-out · Anomalías    │
├─────────────────────────────────────────────────┤
│         Adapter de partner (swappable)           │
│   Hoy: Solution One / UnoGroup                   │
│   Traduce campos Siman → formato del partner     │
│   Gestiona autenticación y transporte            │
└─────────────────────────────────────────────────┘
```

**Por qué esta separación importa:** si UnoGroup es reemplazado por otro partner, solo se reescribe el adapter — sin tocar la API de entrada, sin tocar los orígenes (WMS, App de Guías), sin tocar la lógica de estado. El contrato entre capas es la interfaz interna del adapter, no el formato del partner.

**Consecuencia práctica:** las inconsistencias del contrato de Solution One que ya identificamos (`customer_location_*` vs. `customer_*`, `string(32)` vs. `string(50)` en `external_reference`, estructura de carpetas ambigua) son **detalles del adapter**, no del contrato público del módulo. El módulo los resuelve internamente — los orígenes nunca los ven.

## 5. Interfaz de entrada — API REST asíncrona

**Principio:** el contrato de entrada se expresa en **lenguaje de Siman** (campos nativos de WMS y App de Guías), no en el formato del partner. Esto hace que un cambio de partner no afecte a los orígenes.

```
# Los campos del POST vienen del mundo de Siman:
externorderkey, ext_udf_str10, adddate, bcompany, cphone1...

# No del mundo de UnoGroup/Solution One:
external_reference, customer_name, tracking_order_time...
                ↑ esto lo resuelve el adapter internamente
```

**Patrón:** el módulo responde rápido con `202 Accepted` al recibir la solicitud; la generación del archivo y la subida al partner ocurren de forma asíncrona en un worker. El tiempo de respuesta del módulo no queda acoplado a la latencia/reintentos de un tercero.

**Estructura de endpoints:** `/v1/{origen}/{flujo}` — cada endpoint es un caso de uso de negocio explícito, autoexplicativo en OpenAPI/Swagger.

**Creates (5):**
```
POST /v1/wms/asse          → armado en domicilio desde WMS
POST /v1/wms/ensa          → armado en centro de distribución desde WMS
POST /v1/guias/carm        → armado en domicilio desde guía manual
POST /v1/guias/tarm        → armado en tienda desde formulario nuevo
POST /v1/guias/darm        → desarmado en tienda desde formulario nuevo
```

**Updates (5):**
```
PATCH /v1/wms/asse/{external_reference}
PATCH /v1/wms/ensa/{external_reference}
PATCH /v1/guias/carm/{external_reference}
PATCH /v1/guias/tarm/{external_reference}
PATCH /v1/guias/darm/{external_reference}
```

**Trazabilidad (1):**
```
GET /v1/solicitudes/{external_reference}   → estado interno de todas las sub-órdenes
```

**Extensibilidad (Fase 2):** agregar un nuevo flujo de negocio = 2 endpoints nuevos (create + update), sin romper los existentes. Cancelaciones y reprogramaciones se agregan como `DELETE` o sub-recurso `/reagendar` sobre los mismos recursos — pendiente de confirmar con UnoGroup qué operaciones soportará el partner.

**Pendiente de definir:** autenticación de entrada. Asimetría real entre orígenes:
- **App de Guías** (interno) → libre de definir (API key, mTLS interno, etc.)
- **WMS** → depende del mecanismo de publicación de eventos (Infor ION / polling / bus interno — a confirmar con Cerca Technology).

## 6. Modelo de datos — identidad e idempotencia

`external_reference` cumple **dos roles distintos**, no son llaves competidoras:

| Operación | Llave usada | Comportamiento |
|---|---|---|
| **Create** | `external_reference + sku` (compuesta) | Si ya existe esa combinación exacta → idempotente, no duplica. Si `external_reference` existe pero `sku` es nuevo → crea sub-orden adicional bajo la misma partición (pedido multi-ítem). |
| **Update sin `sku`** | `external_reference` (partición) | Fan-out: aplica el cambio a todos los skus registrados bajo esa partición. |
| **Update con `sku`** | `external_reference + sku` (compuesta) | Aplica el cambio solo a esa sub-orden. Si el sku no está registrado → anomalía, no creación implícita. |

**Estructura jerárquica interna:**

```
external_reference (partición)
  └─ sku (sub-orden única)
       ├─ tracking_status actual
       ├─ archivo(s) generados/subidos a Solution One
       └─ historial de eventos (auditoría)
```

**Por qué el update normalmente no trae `sku`:** en Solution One cada archivo/orden es por sku, pero el evento de WMS (despacho, entrega) es a nivel de pedido completo. WMS no sabe que un pedido generó N órdenes separadas en UnoGroup.

**Decisión de diseño:** aunque negocio confirmó que los pedidos se despachan completos (no hay despachos parciales por ítem), el módulo se diseña para el caso genérico — `sku` opcional en el update — para cubrir errores humanos u operativos futuros sin rediseñar el modelo.

## 7. Máquina de estados — siguiente paso (sin definir en detalle todavía)

Estados del contrato (`tracking_status`): `creada → alistada/despachada → entregada`, más `retornada` (sin flujo que lo dispare, fuera de alcance Fase 1).

**Casos de anomalía ya identificados, pendientes de definir la acción exacta:**
- Update con `sku` que no está registrado bajo ese `external_reference` → anomalía, no se crea implícitamente.
- Update huérfano (`external_reference` no conocido en absoluto) → posible condición de carrera (creación aún no procesada por el worker); requiere margen corto de reintento/espera antes de declararlo anomalía real.
- Transición de estado hacia atrás (ej. `entregada` → `despachada`) → a definir si se ignora, se loguea como anomalía, o se rechaza.

*(Pendiente: tabla completa de transiciones válidas vs. anómalas — próxima sesión de diseño.)*

## 8. Adapter de partner — interfaz de salida hacia Solution One (UnoGroup)

Contrato confirmado por PTI-IRRIS-16 (Rev. 03):

- **Autenticación:** `GET /api/v2/user/token` (Basic Auth) → JWT. El módulo gestiona renovación automática.
- **Carga:** `POST /api/v2/user/files/upload` (Bearer token), un archivo binario por solicitud (transmisión 1 a 1, sin arreglos).
- **Política de reintentos** (ya documentada en `Hallazgos_PTI-IRRIS-16.md`):

| Código | ¿Reintentar? | Acción |
|---|---|---|
| 400 | No automático | Corregir y reenviar con nuevo timestamp |
| 401 | Sí, una vez | Renovar token y reintentar |
| 403 | No | Detener, escalar |
| 413 | No | Validar tamaño, escalar |
| 500 | Sí | Backoff exponencial, máx. 5 intentos |

**Pendiente de confirmar antes de codificar (no asumir un valor):**
- Estructura real de carpetas (`asm/{fecha}/...` vs. `/siman/create/` y `/siman/update/`).
- Nombre real de campo (`customer_location_*` vs. `customer_*`).
- Longitud real de `external_reference` (32 vs. 50).
- Formato exacto de codificación URL del `path`.

## 9. Confirmación de aceptación/rechazo del partner — pendiente de confirmar mecanismo

El contrato documentado (PTI-IRRIS-16) solo cubre el sentido Siman → Solution One. No hay ningún mecanismo de retorno documentado. Cualquier opción depende de lo que Solution One/UnoGroup realmente soporte — no es una decisión que el módulo pueda tomar unilateralmente.

**Opciones reales, de más a menos exigente para UnoGroup:**

1. **Webhook** (push desde UnoGroup hacia un endpoint nuestro). Lo más elegante si existe, pero poco probable si Solution One es un producto genérico de transferencia de archivos usado por UnoGroup para múltiples clientes (este tipo de capacidad suele ser de plataforma, no algo que UnoGroup pueda activar a pedido).
2. **Polling a un endpoint de estado** (ej. `GET /api/v2/files/{id}/status`), si Solution One expone uno — no documentado en el instructivo actual, pero el instructivo está escrito desde la perspectiva de "cómo enviar", no necesariamente agota todo lo que la plataforma ofrece.
3. **Polling de un archivo de resultado**, simétrico al patrón ya conocido (todo en Solution One es basado en archivos, no en API de dominio) — ej. UnoGroup deposita `resultado_{external_reference}_{sku}.json` en una carpeta legible por Siman. De las tres opciones técnicas, es la más coherente con cómo ya sabemos que opera el sistema.
4. **Reporte manual/dashboard** (correo, Excel, portal) — menos automatizable, pero es el mínimo esperable de cualquier proveedor.
5. **Sin feedback alguno** — el estado de hoy; aceptable solo como riesgo documentado, no como diseño objetivo.

**Decisión de diseño (sin esperar la respuesta de UnoGroup):** el módulo se prepara para soportar cualquiera de las opciones 1–3 sin rediseño. La arquitectura async (worker + estado por sub-orden) ya tiene un lugar natural para esto: ya sea por webhook (endpoint receptor que actualiza el estado) o por polling (job programado que hace lo mismo), el resultado es idéntico — transicionar la sub-orden a `ACEPTADA_UNOGROUP` / `RECHAZADA_UNOGROUP`.

**Pregunta a resolver con UnoGroup, antes de comprometerse con una opción:**
> ¿Solution One ofrece algún mecanismo (webhook, endpoint de consulta de estado, o archivo de resultado) para confirmar si un archivo fue aceptado o rechazado a nivel de contenido? Si no existe hoy, ¿se puede solicitar como requerimiento?

## 10. Supuestos explícitos de este borrador

- El mecanismo de entrada desde WMS (Infor ION saliente / polling / bus interno) **no está confirmado**; el diseño de la API de entrada es agnóstico a esto por ahora.
- Los pedidos de WMS se despachan/entregan de forma completa (confirmado por negocio), pero el modelo soporta el caso de actualización parcial por sku como diseño defensivo.
- Un update huérfano puede ser una condición de carrera normal del patrón asíncrono (create aún no procesado), no necesariamente un error — se le da margen antes de marcarlo como anomalía.

## 11. Próximos pasos

1. Definir la máquina de estados completa (transiciones válidas/anómalas, sección 7).
2. Cerrar el formato exacto del payload de cada uno de los 10 endpoints — en lenguaje de Siman, no en lenguaje de Solution One.
3. Definir el contrato interno del adapter (interfaz entre lógica de negocio y adapter de partner).
4. Confirmar el mecanismo de entrada desde WMS (Infor ION vs. polling vs. bus + listener).
5. Confirmar con Tecnología/UnoGroup las inconsistencias del contrato de Solution One listadas en la sección 8.
6. Definir autenticación de entrada para cada origen.
7. Confirmar con UnoGroup qué mecanismo de aceptación/rechazo está disponible (sección 9).
8. Confirmar si UnoGroup soportará cancelación/reprogramación en Fase 2, para definir el verbo correcto (`DELETE` vs. `PATCH` con estado `retornada`).

---

# 2. Arquitectura Técnica

**Proyecto:** HUENSA-001 — Integración de Pedidos que Requieren Ensamble
**Stack:** Spring Boot, Oracle (estándar SQL, versión a confirmar), Lombok, Bean Validation, SLF4J
**Estado:** Borrador inicial — complemento técnico de `Borrador_Diseno_Modulo_Integracion.md`

---

## 1. Estructura de paquetes

```
com.siman.ensamble
├── controller/      10 endpoints de negocio + trazabilidad. DTOs de request/response (lenguaje Siman)
├── service/         Lógica de negocio: idempotencia, fan-out, transición de estado, anomalías
├── adapter/
│   └── solutionone/  Implementación del partner actual: traducción, builder de archivo, cliente HTTP, JWT
├── repository/       Spring Data JPA
├── domain/           Entidades JPA: SolicitudEnsamble, SolicitudHistorial, SolicitudReintento
└── config/           Binding de application.yml, beans condicionales por perfil
```

**Principio de capas (heredado del diseño conceptual):** el Servicio depende de una interfaz (`PartnerEnsambleAdapter`), no de una implementación concreta. El paquete `adapter.solutionone` es hoy la única implementación; reemplazar el partner significa escribir un nuevo paquete `adapter.<nuevopartner>` e intercambiar el `@Bean`, sin tocar `controller`, `service`, `repository` ni `domain`.

```java
public interface PartnerEnsambleAdapter {
  ResultadoEnvio crear(SolicitudEnsamble solicitud);
  ResultadoEnvio actualizar(SolicitudEnsamble solicitud);
}
```

---

## 2. Responsabilidad de cada capa

### 2.1 Controller

- Recibe el DTO de request (uno por flujo: `AsseCreateRequest`, `EnsaCreateRequest`, etc., según el contrato OpenAPI — sección 5).
- Aplica Bean Validation (`@Valid`) — las restricciones (`@NotBlank`, `@Size`, `@Email`) se derivan directo de los `required`/`maxLength`/`format` ya definidos en la especificación OpenAPI.
- Delega al Service. No conoce Solution One ni ningún detalle del partner.
- Responde `202 Accepted` con el DTO `RespuestaAceptada` (estado interno, no `tracking_status` de negocio).

### 2.2 Service

- Dueño de las reglas que ya acordamos en el diseño conceptual:
  - **Idempotencia de creación**: `externorderkey + sku` único — captura `DataIntegrityViolationException` de la constraint `UQ_SOLICITUD_EXTKEY_SKU` y la traduce a `409`.
  - **Fan-out de actualización**: si el request no trae `sku`, busca todas las sub-órdenes bajo ese `externorderkey` y aplica el cambio a cada una.
  - **Validación de transición de estado**: rechaza retrocesos no válidos (ej. `entregada → despachada`).
  - **Manejo de update huérfano**: si no existe ninguna sub-orden para el `externorderkey`, no asume error inmediato — aplica la ventana de tolerancia para condición de carrera (creación aún no procesada) antes de marcar anomalía.
- Invoca `PartnerEnsambleAdapter` (vía la interfaz) para enviar la solicitud — no construye JSON de Solution One directamente.
- Registra en `SolicitudHistorial` cada transición relevante (auditoría).

### 2.3 Adapter (`adapter.solutionone`)

- Traduce el DTO/entidad en lenguaje Siman al JSON del contrato de Solution One (PTI-IRRIS-16).
- Construye el nombre de archivo y la ruta destino según convención documentada (con los `⚠ TODO` ya señalados en `ejemplos-json-adapter-solutionone.md`).
- Gestiona el ciclo de JWT (`GET /api/v2/user/token`, renovación al expirar).
- Sube el archivo (`POST /api/v2/user/files/upload`) y aplica la política de reintentos de la sección 11.2 del instructivo (backoff exponencial para 500, una vez para 401, sin reintento automático para 400/403/413).
- Implementación condicional por perfil (`stub` vs `real`, ver `application.yml`) — en modo `stub`, escribe el archivo generado en disco local en vez de llamar a `data.solution1.us`.

### 2.4 Repository

- Spring Data JPA estándar sobre las 3 entidades. Consultas derivadas para los casos ya identificados:
  - `findByExternorderkeyAndSku(...)` — verificación de idempotencia / update puntual.
  - `findByExternorderkey(...)` — fan-out.
  - `findByEstadoInternoAndProximoIntentoLessThanEqual(...)` (vía `SolicitudReintento`) — candidatos a reintento para el job programado.

### 2.5 Domain (entidades JPA)

Mapeo directo del DDL ya definido (`oracle-ddl-modulo-integracion.sql`). Tres entidades:

```java
@Entity
@Table(name = "SOLICITUD_ENSAMBLE",
       uniqueConstraints = @UniqueConstraint(columnNames = {"EXTERNORDERKEY", "SKU"}))
@Getter @Setter                       // NO @Data — ver nota más abajo
@NoArgsConstructor @AllArgsConstructor @Builder
public class SolicitudEnsamble {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "EXTERNORDERKEY", nullable = false, length = 32)
    private String externorderkey;

    @Column(name = "SKU", nullable = false, length = 50)
    private String sku;

    @Enumerated(EnumType.STRING)
    @Column(name = "FLUJO", nullable = false, length = 10)
    private FlujoEnsamble flujo;       // ASSE, ENSA, CARM, TARM, DARM

    @Enumerated(EnumType.STRING)
    @Column(name = "ESTADO_INTERNO", nullable = false, length = 20)
    private EstadoInterno estadoInterno;

    @Enumerated(EnumType.STRING)
    @Column(name = "TRACKING_STATUS", nullable = false, length = 15)
    private TrackingStatus trackingStatus;

    @Lob
    @Column(name = "PAYLOAD_ORIGEN", nullable = false)
    private String payloadOrigen;

    @Lob
    @Column(name = "PAYLOAD_PARTNER")
    private String payloadPartner;

    // Relación 1-a-N hacia el historial — LAZY por defecto (estándar de industria)
    @OneToMany(mappedBy = "solicitud", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @Builder.Default
    private List<SolicitudHistorial> historial = new ArrayList<>();

    // ... fechas, timestamps según DDL
}
```

**Sobre `@Data` y relaciones lazy:** se evita `@Data` en entidades JPA porque genera `equals()`/`hashCode()`/`toString()` sobre **todos** los campos, incluyendo asociaciones lazy — eso fuerza la inicialización de la colección (`historial`) en cualquier `toString()` o comparación, lo cual rompe el propósito de marcarla `LAZY` y puede disparar `LazyInitializationException` fuera de sesión. Se usa `@Getter`/`@Setter`/`@Builder` explícitos, y si se necesita `equals`/`hashCode`, se define manualmente sobre el `id` únicamente (patrón estándar para entidades JPA).

Todas las relaciones (`@OneToMany`, `@ManyToOne` si se agregan más adelante) se declaran explícitamente `fetch = FetchType.LAZY` — coincide con el estándar de industria que mencionas, y evita el problema N+1 / sobre-carga de datos que trae el `EAGER` por defecto de JPA en colecciones.

---

## 3. DTOs — dos familias, sin mezclar

| Familia | Paquete | Lenguaje | Visibilidad |
|---|---|---|---|
| DTOs de Controller | `controller.dto` | Siman (`externorderkey`, `bcompany`, `extUdfStr1`...) | Públicos, definidos por el contrato OpenAPI |
| DTOs de Adapter | `adapter.solutionone.dto` | Solution One (`external_reference`, `customer_name`...) | Internos, nunca expuestos fuera del adapter |

El mapeo entre ambas familias vive en el `service` (o un `Mapper` dedicado con MapStruct, para evitar boilerplate manual de mapeo campo a campo — combina bien con Lombok, ambos son procesadores de anotaciones en compilación).

---

## 4. Validación

Bean Validation (`jakarta.validation`) en los DTOs del Controller, derivada directamente del contrato OpenAPI:

```java
public record AsseCreateRequest(
    @NotBlank @Size(max = 32) String externorderkey,
    @Size(max = 32) String referencenum,
    @NotBlank @Size(max = 50) String bcompany,
    @NotBlank @Size(max = 19) String cphone1,
    @NotBlank @Email @Size(max = 100) String cemail2,
    @NotBlank @Size(max = 50) String sku,
    @NotNull @Min(1) Integer originalqty,
    @NotNull @Future LocalDateTime deliverydate
    // ...
) {}
```

La validación de **reglas de negocio** (idempotencia, transición de estado, fan-out) no es responsabilidad de Bean Validation — vive en el Service, como ya se describió.

---

## 5. Logging

SLF4J + Lombok `@Slf4j`. Una decisión de diseño explícita, dado que los payloads incluyen PII (nombre, teléfono, correo, dirección, lat/long — ya identificado como pendiente de DPA con UnoGroup en `Preguntas_de_Negocio_HUENSA-001.md`):

- **Nunca** loguear el DTO/entidad completo con datos de cliente en nivel `INFO` o superior.
- A nivel `INFO`: solo identificadores no sensibles (`externorderkey`, `sku`, `flujo`, `estadoInterno`, código HTTP de respuesta del partner).
- A nivel `DEBUG`: payload completo permitido, pero **enmascarado** (ej. `customer_email` → `v***@gmail.com`, `customer_phone` → últimos 4 dígitos visibles) — no en texto plano incluso en debug, dado que los logs pueden terminar en herramientas centralizadas con retención larga.
- El `PAYLOAD_ORIGEN`/`PAYLOAD_PARTNER` persistido en base de datos (no en logs) sí puede contener el dato completo, ya que vive en Oracle con sus propios controles de acceso — distinto del logging, que normalmente tiene una superficie de acceso más amplia.

---

## 6. Especificación OpenAPI y sincronía con el código

El contrato de la API de entrada (Controller) está definido formalmente en:

📄 **`modulo-integracion-ensamble-openapi.yaml`** — OpenAPI 3.0.3

Resumen de los 11 endpoints que ese archivo define (fuente de verdad; no se duplica aquí el detalle de schemas):

| Método | Path | Flujo |
|---|---|---|
| POST | `/wms/asse` | Crear ASSE (armado domicilio, origen WMS) |
| PATCH | `/wms/asse/{externorderkey}` | Actualizar ASSE |
| POST | `/wms/ensa` | Crear ENSA (armado CD, origen WMS) |
| PATCH | `/wms/ensa/{externorderkey}` | Actualizar ENSA |
| POST | `/guias/carm` | Crear CARM (armado domicilio, origen guía) |
| PATCH | `/guias/carm/{externorderkey}` | Actualizar CARM |
| POST | `/guias/tarm` | Crear TARM (armado tienda, formulario nuevo) |
| PATCH | `/guias/tarm/{externorderkey}` | Actualizar TARM ⚠ tracking_status de cierre sin definir |
| POST | `/guias/darm` | Crear DARM (desarmado tienda, formulario nuevo) |
| PATCH | `/guias/darm/{externorderkey}` | Actualizar DARM ⚠ mismo pendiente que TARM |
| GET | `/solicitudes/{externorderkey}` | Trazabilidad — estado interno de sub-órdenes |

### 6.1 Estrategia: scaffold inicial + ownership del desarrollador

El proyecto usa un enfoque **"generate once, own forever"** — intermedio entre generación automática continua y escritura puramente manual:

**Paso 1 — Scaffold inicial (una sola vez):**

Correr el generador para producir el esqueleto de interfaces y DTOs como punto de partida:

```bash
mvn openapi-generator:generate \
  -Dopenapi.generator.maven.plugin.inputSpec=src/main/resources/openapi/modulo-integracion-ensamble-openapi.yaml \
  -Dopenapi.generator.maven.plugin.generatorName=spring \
  -Dopenapi.generator.maven.plugin.configOptions.interfaceOnly=true \
  -Dopenapi.generator.maven.plugin.configOptions.useSpringBoot3=true \
  -Dopenapi.generator.maven.plugin.configOptions.useTags=true
```

**Paso 2 — Tomar ownership:**

Copiar los archivos generados de `target/generated-sources/openapi/` a `src/main/java/com/siman/ensamble/` y commitearlos al repositorio. Desde ese momento son **código del proyecto**, no código generado — el desarrollador puede editarlos, refactorizarlos y darles mantenimiento como cualquier otra clase.

**Paso 3 — Desactivar la generación automática en el build:**

El plugin de Maven se configura o se elimina para no correr en cada `mvn compile`, evitando sobreescribir cambios manuales.

**Paso 4 — Sincronía posterior asistida por IA:**

Cuando el contrato cambia (se edita el YAML), el flujo es:

```
1. Editar el YAML primero  →  diseño antes que código
2. Pedir a Claude Code que identifique qué DTOs/interfaces cambian
3. Claude Code actualiza las clases afectadas
4. El compilador detecta si algo rompió en Service/Controller (breakage intencional y útil)
5. El desarrollador revisa y aprueba
```

Este flujo preserva los dos beneficios clave: el YAML sigue siendo la fuente de diseño, y el código generado puede ser personalizado sin miedo a que un build lo sobreescriba.

### 6.2 Por qué este enfoque y no generación automática continua

| | Generación automática continua | Scaffold + AI-assisted |
|---|---|---|
| Sincronía YAML↔código | Garantizada en cada build | Por disciplina, asistida por IA |
| Personalización del código | No — el generador sobreescribe | Sí — total |
| Complejidad del build | Mayor | Menor |
| Control del desarrollador | Bajo | Alto |
| Adecuado para equipos pequeños con criterio técnico | No ideal | Sí |

La elección es coherente con el modo de trabajo del equipo (AI-assisted development, no vibe coding): el desarrollador mantiene criterio sobre cada cambio, y Claude Code actúa como asistente que acelera la detección de divergencias y la actualización del código afectado.

---

## 7. Dependencias clave (`pom.xml`, resumen)

```xml
<dependency>
  <groupId>org.springframework.boot</groupId>
  <artifactId>spring-boot-starter-web</artifactId>
</dependency>
<dependency>
<groupId>org.springframework.boot</groupId>
<artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>
<dependency>
<groupId>org.springframework.boot</groupId>
<artifactId>spring-boot-starter-validation</artifactId>
</dependency>
<dependency>
<groupId>com.oracle.database.jdbc</groupId>
<artifactId>ojdbc11</artifactId>
<!-- versión a confirmar junto con la versión de Oracle del servidor -->
</dependency>
<dependency>
<groupId>com.h2database</groupId>
<artifactId>h2</artifactId>
<scope>runtime</scope>
<!-- perfil local-stub únicamente -->
</dependency>
<dependency>
<groupId>org.projectlombok</groupId>
<artifactId>lombok</artifactId>
<optional>true</optional>
</dependency>
<dependency>
<groupId>org.mapstruct</groupId>
<artifactId>mapstruct</artifactId>
</dependency>
```

---

## 8. Pendientes que afectan directamente la implementación

| # | Pendiente | Afecta |
|---|---|---|
| 1 | Mecanismo real de entrada de eventos WMS (ION/polling/bus) | `controller` — si no es REST directo, se necesita un componente adaptador adicional de entrada |
| 2 | Versión real de Oracle | `pom.xml` (driver), posible dialect explícito de Hibernate |
| 3 | Credenciales y ambiente sandbox de Solution One | `adapter.solutionone` — bloquea pasar de perfil `stub` a `real` |
| 4 | Nombre real de campo (`customer_location_*` vs `customer_*`) y longitud de `external_reference` | `adapter.solutionone.dto` y builder de JSON |
| 5 | Mecanismo de confirmación de aceptación/rechazo de UnoGroup | Determina si se agrega un `@Scheduled` de polling, un endpoint receptor de webhook, o ninguno por ahora |
| 6 | `tracking_status` de cierre para TARM/DARM | `service` — bloquea cerrar la máquina de estados completa para esos dos flujos |

*(Detalle completo de cada uno: ver `Borrador_Diseno_Modulo_Integracion.md` y `Preguntas_de_Negocio_HUENSA-001.md`.)*

---

# 3. Especificación OpenAPI 3.0

```yaml
openapi: 3.0.3
info:
  title: Módulo de Integración de Servicios de Ensamble
  description: >
    API de entrada del Módulo de Integración (capa anti-corrupción) entre los orígenes
    de Siman (Infor WMS, App de Guías Manuales) y el partner de servicios de ensamble
    (hoy: UnoGroup / Solution One).

    Principio de diseño: el contrato se expresa en lenguaje de Siman (campos nativos de
    WMS y App de Guías). La traducción al formato del partner ocurre internamente en el
    adapter, de forma que un cambio de partner no afecte este contrato.

    Patrón: cada creación/actualización responde 202 Accepted de inmediato; el
    procesamiento (traducción, subida al partner, reintentos) ocurre de forma
    asíncrona en un worker interno.
  version: "1.0.0-borrador"
  contact:
    name: Equipo de Tecnología e Innovación - Siman

servers:
  - url: https://api.siman.com/ensamble/v1
    description: Borrador — URL definitiva pendiente de confirmar

tags:
  - name: WMS - ASSE
    description: Armado en domicilio del cliente, originado en Infor WMS
  - name: WMS - ENSA
    description: Armado en Centro de Distribución, originado en Infor WMS
  - name: Guías - CARM
    description: Armado en domicilio, originado en guía manual (Retiro y Entrega)
  - name: Guías - TARM
    description: Armado en tienda, originado en formulario nuevo
  - name: Guías - DARM
    description: Desarmado en tienda, originado en formulario nuevo
  - name: Trazabilidad
    description: Consulta de estado interno de solicitudes

paths:
  # ============================================================
  # WMS - ASSE (armado en domicilio, origen WMS)
  # ============================================================
  /wms/asse:
    post:
      tags: [WMS - ASSE]
      summary: Crear solicitud de armado en domicilio (ASSE) desde WMS
      description: >
        Disparado por el evento "Orden Created" de Infor WMS cuando detecta
        un ítem con ext_udf_str10 = ASSE.
      operationId: crearSolicitudWmsAsse
      requestBody:
        required: true
        content:
          application/json:
            schema:
              $ref: '#/components/schemas/SolicitudArmadoDomicilioCreate'
            example:
              externorderkey: "9013059587"
              referencenum: "90125424182"
              sku: "104929691"
              bcompany: "Víctor Camilo Robleto"
              cphone1: "+50362333852"
              cemail2: "vcao@gmail.com"
              extUdfStr8: false
              caddress1: "Ciudad Real Tenerife 100"
              ccity: "San Sebastián Salitrillo"
              cstate: "Santa Ana"
              extUdfStr1: 13.9677874
              extUdfStr2: -89.6334028
              extUdfStr4: "Samsung"
              extUdfStr3: "TV"
              skuDescripcion: "Mueble de madera n°5"
              originalqty: 1
              adddate: "2026-04-10T05:00:00.000Z"
              deliverydate: "2026-04-12T08:00:00.000Z"
      responses:
        '202':
          $ref: '#/components/responses/Aceptada'
        '400':
          $ref: '#/components/responses/SolicitudInvalida'
        '409':
          $ref: '#/components/responses/ConflictoIdempotencia'

  /wms/asse/{externorderkey}:
    patch:
      tags: [WMS - ASSE]
      summary: Actualizar estado de solicitud(es) ASSE
      description: >
        Disparado por despacho (evento UP06) o por confirmación de entrega
        (notificación de Beetrack a WMS). Si no se especifica sku, aplica
        fan-out a todos los skus registrados bajo este externorderkey.
      operationId: actualizarSolicitudWmsAsse
      parameters:
        - $ref: '#/components/parameters/ExternorderkeyPath'
      requestBody:
        required: true
        content:
          application/json:
            schema:
              $ref: '#/components/schemas/ActualizacionTracking'
            example:
              sku: "104929691"
              estado: despachada
              fechaReal: "2026-04-11T08:00:00.000Z"
      responses:
        '202':
          $ref: '#/components/responses/Aceptada'
        '400':
          $ref: '#/components/responses/SolicitudInvalida'
        '404':
          $ref: '#/components/responses/OrdenNoEncontrada'
        '409':
          $ref: '#/components/responses/TransicionInvalida'

  # ============================================================
  # WMS - ENSA (armado en Centro de Distribución, origen WMS)
  # ============================================================
  /wms/ensa:
    post:
      tags: [WMS - ENSA]
      summary: Crear solicitud de armado en Centro de Distribución (ENSA) desde WMS
      description: >
        Disparado por el evento "Orden Created" de Infor WMS cuando detecta
        un ítem con ext_udf_str10 = ENSA.
      operationId: crearSolicitudWmsEnsa
      requestBody:
        required: true
        content:
          application/json:
            schema:
              $ref: '#/components/schemas/SolicitudArmadoCDCreate'
      responses:
        '202':
          $ref: '#/components/responses/Aceptada'
        '400':
          $ref: '#/components/responses/SolicitudInvalida'
        '409':
          $ref: '#/components/responses/ConflictoIdempotencia'

  /wms/ensa/{externorderkey}:
    patch:
      tags: [WMS - ENSA]
      summary: Actualizar estado de solicitud(es) ENSA
      description: >
        Disparado por Pack Completado (evento UP05). No interviene Beetrack
        en este flujo — el armado ocurre antes de despacho.
      operationId: actualizarSolicitudWmsEnsa
      parameters:
        - $ref: '#/components/parameters/ExternorderkeyPath'
      requestBody:
        required: true
        content:
          application/json:
            schema:
              $ref: '#/components/schemas/ActualizacionTracking'
      responses:
        '202':
          $ref: '#/components/responses/Aceptada'
        '400':
          $ref: '#/components/responses/SolicitudInvalida'
        '404':
          $ref: '#/components/responses/OrdenNoEncontrada'
        '409':
          $ref: '#/components/responses/TransicionInvalida'

  # ============================================================
  # Guías - CARM (armado en domicilio, origen guía manual)
  # ============================================================
  /guias/carm:
    post:
      tags: [Guías - CARM]
      summary: Crear solicitud de armado en domicilio (CARM) desde guía manual
      description: >
        Disparado cuando el operador marca "¿requiere ensamble?" = Sí en la
        guía de Retiro y Entrega. Se asume siempre tipo armado/domicilio.
        Se genera una solicitud por cada ítem de la guía.
      operationId: crearSolicitudGuiasCarm
      requestBody:
        required: true
        content:
          application/json:
            schema:
              $ref: '#/components/schemas/SolicitudArmadoDomicilioCreate'
      responses:
        '202':
          $ref: '#/components/responses/Aceptada'
        '400':
          $ref: '#/components/responses/SolicitudInvalida'
        '409':
          $ref: '#/components/responses/ConflictoIdempotencia'

  /guias/carm/{externorderkey}:
    patch:
      tags: [Guías - CARM]
      summary: Actualizar estado de solicitud(es) CARM
      description: Disparado por confirmación de guía entregada (Beetrack).
      operationId: actualizarSolicitudGuiasCarm
      parameters:
        - $ref: '#/components/parameters/ExternorderkeyPath'
      requestBody:
        required: true
        content:
          application/json:
            schema:
              $ref: '#/components/schemas/ActualizacionTracking'
      responses:
        '202':
          $ref: '#/components/responses/Aceptada'
        '400':
          $ref: '#/components/responses/SolicitudInvalida'
        '404':
          $ref: '#/components/responses/OrdenNoEncontrada'
        '409':
          $ref: '#/components/responses/TransicionInvalida'

  # ============================================================
  # Guías - TARM (armado en tienda, formulario nuevo)
  # ============================================================
  /guias/tarm:
    post:
      tags: [Guías - TARM]
      summary: Crear solicitud de armado en tienda (TARM) desde formulario nuevo
      description: >
        Origen pedido tipo 63. Servicio ejecutado dentro de la misma tienda,
        sin intervención de Beetrack.
      operationId: crearSolicitudGuiasTarm
      requestBody:
        required: true
        content:
          application/json:
            schema:
              $ref: '#/components/schemas/SolicitudArmadoTiendaCreate'
      responses:
        '202':
          $ref: '#/components/responses/Aceptada'
        '400':
          $ref: '#/components/responses/SolicitudInvalida'
        '409':
          $ref: '#/components/responses/ConflictoIdempotencia'

  /guias/tarm/{externorderkey}:
    patch:
      tags: [Guías - TARM]
      summary: Actualizar estado de solicitud(es) TARM
      description: >
        ⚠ Pendiente: el contrato del partner (Solution One) no define un
        tracking_status semánticamente válido para cierre de un servicio en
        tienda sin Beetrack. A confirmar con UnoGroup antes de finalizar.
      operationId: actualizarSolicitudGuiasTarm
      parameters:
        - $ref: '#/components/parameters/ExternorderkeyPath'
      requestBody:
        required: true
        content:
          application/json:
            schema:
              $ref: '#/components/schemas/ActualizacionTracking'
      responses:
        '202':
          $ref: '#/components/responses/Aceptada'
        '400':
          $ref: '#/components/responses/SolicitudInvalida'
        '404':
          $ref: '#/components/responses/OrdenNoEncontrada'
        '409':
          $ref: '#/components/responses/TransicionInvalida'

  # ============================================================
  # Guías - DARM (desarmado en tienda, formulario nuevo)
  # ============================================================
  /guias/darm:
    post:
      tags: [Guías - DARM]
      summary: Crear solicitud de desarmado en tienda (DARM) desde formulario nuevo
      description: >
        Primer momento del flujo de 3 pasos (Desarmado → Retiro/Entrega → Armado).
        Incluye vínculo a la guía de retiro/entrega relacionada.
      operationId: crearSolicitudGuiasDarm
      requestBody:
        required: true
        content:
          application/json:
            schema:
              $ref: '#/components/schemas/SolicitudDesarmadoTiendaCreate'
      responses:
        '202':
          $ref: '#/components/responses/Aceptada'
        '400':
          $ref: '#/components/responses/SolicitudInvalida'
        '409':
          $ref: '#/components/responses/ConflictoIdempotencia'

  /guias/darm/{externorderkey}:
    patch:
      tags: [Guías - DARM]
      summary: Actualizar estado de solicitud(es) DARM
      description: >
        ⚠ Mismo pendiente que TARM: tracking_status de cierre sin Beetrack
        no está definido en el contrato del partner.
      operationId: actualizarSolicitudGuiasDarm
      parameters:
        - $ref: '#/components/parameters/ExternorderkeyPath'
      requestBody:
        required: true
        content:
          application/json:
            schema:
              $ref: '#/components/schemas/ActualizacionTracking'
      responses:
        '202':
          $ref: '#/components/responses/Aceptada'
        '400':
          $ref: '#/components/responses/SolicitudInvalida'
        '404':
          $ref: '#/components/responses/OrdenNoEncontrada'
        '409':
          $ref: '#/components/responses/TransicionInvalida'

  # ============================================================
  # Trazabilidad
  # ============================================================
  /solicitudes/{externorderkey}:
    get:
      tags: [Trazabilidad]
      summary: Consultar estado interno de todas las sub-órdenes de un pedido
      operationId: consultarSolicitudes
      parameters:
        - $ref: '#/components/parameters/ExternorderkeyPath'
      responses:
        '200':
          description: Estado actual de todas las sub-órdenes (por sku) bajo este externorderkey
          content:
            application/json:
              schema:
                $ref: '#/components/schemas/EstadoSolicitudes'
        '404':
          $ref: '#/components/responses/OrdenNoEncontrada'

components:
  parameters:
    ExternorderkeyPath:
      name: externorderkey
      in: path
      required: true
      description: ID de orden en el sistema de origen (Siman) — campo nativo de Infor WMS
      schema:
        type: string
        maxLength: 32
        example: "9013059587"

  responses:
    Aceptada:
      description: >
        Solicitud aceptada para procesamiento asíncrono. No implica que el
        partner (UnoGroup) ya la haya recibido o validado — ver sección de
        confirmación de aceptación/rechazo en el documento de diseño.
      content:
        application/json:
          schema:
            $ref: '#/components/schemas/RespuestaAceptada'
    SolicitudInvalida:
      description: La solicitud no cumple las validaciones del contrato (campos faltantes, formato inválido)
      content:
        application/json:
          schema:
            $ref: '#/components/schemas/Error'
    OrdenNoEncontrada:
      description: >
        No existe ninguna sub-orden registrada bajo este externorderkey (y/o sku).
        Puede ser una condición de carrera transitoria (create aún no procesado
        por el worker) — el cliente debería reintentar antes de asumir error real.
      content:
        application/json:
          schema:
            $ref: '#/components/schemas/Error'
    ConflictoIdempotencia:
      description: >
        Ya existe una sub-orden con este externorderkey + sku. La solicitud se
        considera duplicada y no se vuelve a crear (idempotencia de creación).
      content:
        application/json:
          schema:
            $ref: '#/components/schemas/RespuestaAceptada'
    TransicionInvalida:
      description: >
        El estado solicitado no es una transición válida desde el estado
        actual de la sub-orden (ej. retroceder de "entregada" a "despachada").
      content:
        application/json:
          schema:
            $ref: '#/components/schemas/Error'

  schemas:
    # ---- Bases comunes ----
    DatosCliente:
      type: object
      required: [bcompany, cphone1, cemail2]
      properties:
        bcompany:
          type: string
          maxLength: 50
          description: Nombre del cliente (campo nativo WMS)
        cphone1:
          type: string
          maxLength: 19
          description: Teléfono del cliente
        cemail2:
          type: string
          maxLength: 100
          format: email
        extUdfStr8:
          type: boolean
          description: Indicador de cliente VIP

    DatosUbicacion:
      type: object
      required: [caddress1, ccity, cstate]
      properties:
        caddress1:
          type: string
          maxLength: 250
          description: Dirección concatenada
        ccity:
          type: string
          maxLength: 50
        cstate:
          type: string
          maxLength: 50
          description: Departamento/Estado
        extUdfStr1:
          type: number
          format: float
          description: Latitud
        extUdfStr2:
          type: number
          format: float
          description: Longitud

    DatosProducto:
      type: object
      required: [sku, skuDescripcion, originalqty]
      properties:
        sku:
          type: string
          maxLength: 50
        extUdfStr4:
          type: string
          maxLength: 50
          description: Marca
        extUdfStr3:
          type: string
          maxLength: 50
          description: Categoría
        skuDescripcion:
          type: string
          maxLength: 50
        originalqty:
          type: integer
          minimum: 1

    # ---- Payloads de creación por flujo ----
    SolicitudArmadoDomicilioCreate:
      description: Payload común a ASSE (origen WMS) y CARM (origen guía manual)
      allOf:
        - type: object
          required: [externorderkey, adddate, deliverydate]
          properties:
            externorderkey:
              type: string
              maxLength: 32
              description: ID de orden en sistema de origen (Siman)
            referencenum:
              type: string
              maxLength: 32
              description: Número de factura del cliente
            adddate:
              type: string
              format: date-time
              description: Fecha de ingreso en el sistema de origen
            deliverydate:
              type: string
              format: date-time
              description: Fecha estimada de entrega
        - $ref: '#/components/schemas/DatosCliente'
        - $ref: '#/components/schemas/DatosUbicacion'
        - $ref: '#/components/schemas/DatosProducto'

    SolicitudArmadoCDCreate:
      description: Payload para ENSA — sin datos de cliente/ubicación (servicio en CD, no en domicilio)
      allOf:
        - type: object
          required: [externorderkey, adddate, whseid]
          properties:
            externorderkey:
              type: string
              maxLength: 32
            adddate:
              type: string
              format: date-time
            whseid:
              type: string
              description: Identificador de bodega/CD, usado como referencia de ubicación de servicio
        - $ref: '#/components/schemas/DatosProducto'

    SolicitudArmadoTiendaCreate:
      description: Payload para TARM — servicio en tienda, sin Beetrack
      allOf:
        - type: object
          required: [externorderkey, tiendaSolicitante, departamentoSolicitante]
          properties:
            externorderkey:
              type: string
              maxLength: 32
              description: "Para TARM: identificador del formulario / pedido tipo 63"
            tiendaSolicitante:
              type: string
              description: Código de tienda donde se ejecuta el servicio
            departamentoSolicitante:
              type: string
        - $ref: '#/components/schemas/DatosProducto'

    SolicitudDesarmadoTiendaCreate:
      description: Payload para DARM — primer momento del flujo de 3 pasos
      allOf:
        - type: object
          required: [externorderkey, tiendaSolicitante, guiaRelacionada]
          properties:
            externorderkey:
              type: string
              maxLength: 32
            tiendaSolicitante:
              type: string
            guiaRelacionada:
              type: string
              description: >
                Vínculo a la futura guía de retiro/entrega (momento 2 del flujo).
                ⚠ Pendiente confirmar si este vínculo también debe enviarse al partner.
        - $ref: '#/components/schemas/DatosProducto'

    # ---- Actualización (genérica entre flujos) ----
    ActualizacionTracking:
      type: object
      required: [estado]
      properties:
        sku:
          type: string
          maxLength: 50
          description: >
            Opcional. Si se omite, la actualización aplica a todos los skus
            registrados bajo este externorderkey (fan-out).
        estado:
          type: string
          enum: [creada, alistada, despachada, entregada, retornada]
          description: >
            ⚠ "retornada" sin flujo de negocio definido — fuera de alcance Fase 1.
        fechaReal:
          type: string
          format: date-time
          description: Fecha real del evento (despacho o entrega), si aplica

    # ---- Respuestas ----
    RespuestaAceptada:
      type: object
      properties:
        externorderkey:
          type: string
        sku:
          type: string
        estadoInterno:
          type: string
          enum: [RECIBIDA, EN_PROCESO, ENVIADA_PARTNER, ACEPTADA_PARTNER, RECHAZADA_PARTNER]
          description: >
            Estado interno del módulo, no confundir con tracking_status del
            partner. ACEPTADA_PARTNER / RECHAZADA_PARTNER dependen del
            mecanismo de confirmación aún no definido con UnoGroup.

    EstadoSolicitudes:
      type: object
      properties:
        externorderkey:
          type: string
        subOrdenes:
          type: array
          items:
            type: object
            properties:
              sku:
                type: string
              flujo:
                type: string
                enum: [ASSE, ENSA, CARM, TARM, DARM]
              estadoInterno:
                type: string
                enum: [RECIBIDA, EN_PROCESO, ENVIADA_PARTNER, ACEPTADA_PARTNER, RECHAZADA_PARTNER]
              trackingStatus:
                type: string
                enum: [creada, alistada, despachada, entregada, retornada]
              ultimaActualizacion:
                type: string
                format: date-time

    Error:
      type: object
      properties:
        codigo:
          type: string
        mensaje:
          type: string

```

---

# 4. DDL de Oracle

```sql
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

```

---

# 5. application.yml

```yaml
# ============================================================
# Módulo de Integración de Servicios de Ensamble
# Configuración base — Spring Boot
# ============================================================
# Principio: ninguna versión de Oracle ni credencial de UnoGroup
# está hardcodeada. Todo viene de configuración externa
# (variables de entorno / vault), con defaults seguros para
# desarrollo local en modo stub.
# ============================================================

spring:
  application:
    name: modulo-integracion-ensamble

  profiles:
    active: ${SPRING_PROFILES_ACTIVE:local-stub}

  datasource:
    url: ${DB_URL:jdbc:h2:mem:ensambledb;MODE=Oracle} # ⚠ ver nota perfiles abajo
    username: ${DB_USERNAME:sa}
    password: ${DB_PASSWORD:}
    driver-class-name: ${DB_DRIVER:org.h2.Driver}

  jpa:
    # No se fija dialect específico de versión de Oracle (ej. Oracle12cDialect
    # vs OracleDialect de Hibernate 6+) — se resuelve por perfil, no aquí.
    hibernate:
      ddl-auto: validate   # el DDL real vive en oracle-ddl-modulo-integracion.sql, no en Hibernate auto-generate
    show-sql: false

# ----------------------------------------------------------
# Configuración propia del módulo — todo externalizable
# ----------------------------------------------------------
ensamble:

  adapter:
    # Selector explícito de implementación del adapter.
    # 'stub'  → genera JSON y lo guarda/loguea localmente, no llama a ningún sistema externo
    # 'real'  → llama de verdad a Solution One (requiere credenciales completas abajo)
    modo: ${ADAPTER_MODO:stub}

    solutionone:
      base-url: ${SOLUTIONONE_BASE_URL:https://data.solution1.us}
      token-path: ${SOLUTIONONE_TOKEN_PATH:/api/v2/user/token}
      upload-path: ${SOLUTIONONE_UPLOAD_PATH:/api/v2/user/files/upload}
      # Basic Auth — nunca hardcodear; vacíos por defecto para forzar
      # configuración explícita antes de poder usar modo=real
      usuario: ${SOLUTIONONE_USUARIO:}
      password: ${SOLUTIONONE_PASSWORD:}
      # ⚠ TODO confirmar con UnoGroup: estructura real de carpetas
      # (asm/{fecha}/ vs /siman/create|update/) — ver hallazgos PTI-IRRIS-16
      ruta-base: ${SOLUTIONONE_RUTA_BASE:asm}
      # Política de reintentos (ya documentada en el instructivo, sección 11.2)
      reintentos:
        max-intentos: ${SOLUTIONONE_MAX_INTENTOS:5}
        backoff-inicial-ms: ${SOLUTIONONE_BACKOFF_MS:1000}
        backoff-multiplicador: 2

    # Carpeta local donde el adapter en modo stub escribe los archivos
    # JSON generados, simulando lo que subiría a Solution One.
    stub:
      directorio-salida: ${ADAPTER_STUB_DIR:./stub-output/solutionone}

  origenes:
    wms:
      # Mecanismo de publicación de eventos aún sin confirmar
      # (Infor ION saliente / polling / bus interno + adaptador).
      # Se deja como selector para no comprometer una arquitectura
      # de entrada específica antes de tener la respuesta.
      mecanismo: ${WMS_MECANISMO:pendiente-confirmar}
      # Solo aplica si mecanismo=polling
      polling:
        habilitado: ${WMS_POLLING_HABILITADO:false}
        intervalo-segundos: ${WMS_POLLING_INTERVALO:60}

    guias:
      auth:
        tipo: ${GUIAS_AUTH_TIPO:api-key}
        api-key: ${GUIAS_API_KEY:}

---
# ============================================================
# Perfil: local-stub (default)
# Sin Oracle real, sin UnoGroup real. Para desarrollo/demo.
# ============================================================
spring:
  config:
    activate:
      on-profile: local-stub
  datasource:
    url: jdbc:h2:mem:ensambledb;MODE=Oracle;DB_CLOSE_DELAY=-1
    driver-class-name: org.h2.Driver

ensamble:
  adapter:
    modo: stub

---
# ============================================================
# Perfil: oracle (cuando se confirme versión/instancia real)
# ============================================================
# ⚠ TODO: una vez confirmada la versión de Oracle, fijar aquí
# el dialect correcto de Hibernate. Hibernate 6+ generalmente
# autodetecta la versión vía JDBC metadata, por lo que NO se
# fija un dialect explícito salvo que se confirme necesario.
spring:
  config:
    activate:
      on-profile: oracle
  datasource:
    url: ${DB_URL}              # obligatorio en este perfil, sin default
    username: ${DB_USERNAME}
    password: ${DB_PASSWORD}
    driver-class-name: oracle.jdbc.OracleDriver

---
# ============================================================
# Perfil: solutionone-real (cuando se reciban credenciales)
# ============================================================
spring:
  config:
    activate:
      on-profile: solutionone-real

ensamble:
  adapter:
    modo: real
    solutionone:
      usuario: ${SOLUTIONONE_USUARIO}    # obligatorio, sin default
      password: ${SOLUTIONONE_PASSWORD}  # obligatorio, sin default

```

---

# 6. Resumen de Pendientes

Estos puntos están señalados en detalle dentro de las secciones 1 y 2, pero se listan aquí
de forma consolidada porque afectan decisiones concretas de implementación. Ninguno bloquea
empezar a construir — todos tienen un valor por defecto seguro (stub, configuración
externalizada, o supuesto documentado) mientras se confirman.

| # | Pendiente | Afecta | Mitigación actual |
|---|---|---|---|
| 1 | Mecanismo real de entrada de eventos WMS (Infor ION saliente / polling / bus interno) | Capa `controller`, posible componente adaptador de entrada adicional | Configuración `ensamble.origenes.wms.mecanismo=pendiente-confirmar` en `application.yml` |
| 2 | Versión real de Oracle | Driver JDBC, posible dialect explícito de Hibernate | DDL usa SQL estándar (CLOB+IS JSON, IDENTITY) compatible con 12c+; Hibernate 6+ autodetecta versión |
| 3 | Credenciales y ambiente sandbox de Solution One | `adapter.solutionone` | Perfil `local-stub` activo por defecto; adapter no llama a ningún sistema externo hasta perfil `solutionone-real` |
| 4 | Nombre real de campo (`customer_location_*` vs `customer_*`) y longitud de `external_reference` (32 vs 50) | `adapter.solutionone.dto`, builder de archivo JSON | Documentado con ⚠ TODO en cada ejemplo; adapter usa la versión de tabla por defecto |
| 5 | Mecanismo de confirmación de aceptación/rechazo del partner (webhook / polling / archivo de resultado / ninguno) | Determina si se agrega `@Scheduled`, endpoint receptor, o se deja como deuda documentada | Estado interno `ACEPTADA_PARTNER`/`RECHAZADA_PARTNER` ya modelado en BD y OpenAPI, sin mecanismo de transición automática aún |
| 6 | `tracking_status` de cierre para TARM/DARM (sin valor semánticamente válido en el enum del contrato) | `service`, máquina de estados de esos 2 flujos | Marcado explícitamente con ⚠ en la especificación OpenAPI (descripción de los endpoints PATCH) |
| 7 | Cancelación y reprogramación de órdenes | Fuera de alcance Fase 1 (decisión de negocio confirmada) | No implementado; `tracking_status: retornada` reservado en el modelo pero sin flujo que lo dispare |
| 8 | Ubicación del Formulario nuevo TARM/DARM (¿dentro de App de Guías o aplicativo separado?) | Define si el origen `guias` es un solo cliente HTTP o dos | No bloquea el contrato de API (ambos casos llaman a los mismos endpoints `/guias/*`) |

**Nota para la sesión de implementación:** ninguno de estos pendientes debería traducirse en
lógica condicional compleja dentro del código de negocio. La estrategia ya adoptada es
"configuración externa + valor seguro por defecto + marca explícita en el contrato/código
(⚠ TODO o equivalente)" — mantener esa misma disciplina al implementar evita tener que
revisar lógica de negocio cuando se resuelvan estas preguntas; en la mayoría de los casos
debería bastar con cambiar una variable de entorno o un perfil de Spring.