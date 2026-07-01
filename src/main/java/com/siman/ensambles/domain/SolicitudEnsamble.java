package com.siman.ensambles.domain;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Sub-orden única (externorderkey + sku). Unidad atómica del Módulo de Integración.
 * Mapeo 1:1 con db/oracle-ddl-modulo-integracion.sql.
 *
 * NO @Data: generaría equals/hashCode/toString sobre todos los campos, incluida
 * la colección lazy "historial" - eso fuerza su inicialización fuera de sesión.
 */
@Entity
@Table(name = "SOLICITUD_ENSAMBLE",
       uniqueConstraints = @UniqueConstraint(name = "UQ_SOLICITUD_EXTKEY_SKU", columnNames = {"EXTERNORDERKEY", "SKU"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SolicitudEnsamble {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "EXTERNORDERKEY", nullable = false, length = 32)
    private String externorderkey;

    @Column(name = "SKU", nullable = false, length = 50)
    private String sku;

    @Enumerated(EnumType.STRING)
    @Column(name = "FLUJO", nullable = false, length = 10)
    private FlujoEnsamble flujo;

    @Enumerated(EnumType.STRING)
    @Column(name = "ESTADO_INTERNO", nullable = false, length = 20)
    @Builder.Default
    private EstadoInterno estadoInterno = EstadoInterno.RECIBIDA;

    // TrackingStatusConverter (autoApply) gestiona el mapeo lowercase <-> enum
    @Column(name = "TRACKING_STATUS", nullable = false, length = 15)
    @Builder.Default
    private TrackingStatus trackingStatus = TrackingStatus.CREADA;

    @Lob
    @Column(name = "PAYLOAD_ORIGEN", nullable = false)
    private String payloadOrigen;

    @Lob
    @Column(name = "PAYLOAD_PARTNER")
    private String payloadPartner;

    @Column(name = "NOMBRE_ARCHIVO", length = 120)
    private String nombreArchivo;

    @Column(name = "FECHA_CREACION", nullable = false)
    private OffsetDateTime fechaCreacion;

    @Column(name = "FECHA_ACTUALIZACION", nullable = false)
    private OffsetDateTime fechaActualizacion;

    @Column(name = "FECHA_ORDEN")
    private OffsetDateTime fechaOrden;

    @Column(name = "FECHA_DESPACHO_PLAN")
    private OffsetDateTime fechaDespachoPlan;

    @Column(name = "FECHA_ENTREGA_PLAN")
    private OffsetDateTime fechaEntregaPlan;

    @Column(name = "FECHA_DESPACHO_REAL")
    private OffsetDateTime fechaDespachoReal;

    @Column(name = "FECHA_ENTREGA_REAL")
    private OffsetDateTime fechaEntregaReal;

    @OneToMany(mappedBy = "solicitud", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @Builder.Default
    private List<SolicitudHistorial> historial = new ArrayList<>();

    @PrePersist
    void prePersist() {
        OffsetDateTime now = OffsetDateTime.now();
        if (fechaCreacion == null) {
            fechaCreacion = now;
        }
        fechaActualizacion = now;
    }

    @PreUpdate
    void preUpdate() {
        fechaActualizacion = OffsetDateTime.now();
    }
}
