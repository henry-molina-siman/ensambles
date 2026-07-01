package com.siman.ensambles.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;

@Entity
@Table(name = "SOLICITUD_HISTORIAL")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SolicitudHistorial {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "SOLICITUD_ID", nullable = false)
    private SolicitudEnsamble solicitud;

    @Enumerated(EnumType.STRING)
    @Column(name = "ESTADO_INTERNO_ANT", length = 20)
    private EstadoInterno estadoInternoAnt;

    @Enumerated(EnumType.STRING)
    @Column(name = "ESTADO_INTERNO_NVO", nullable = false, length = 20)
    private EstadoInterno estadoInternoNvo;

    @Column(name = "TRACKING_STATUS_ANT", length = 15)
    private TrackingStatus trackingStatusAnt;

    @Column(name = "TRACKING_STATUS_NVO", length = 15)
    private TrackingStatus trackingStatusNvo;

    @Column(name = "EVENTO", nullable = false, length = 50)
    private String evento;

    @Column(name = "DETALLE", length = 500)
    private String detalle;

    @Column(name = "FECHA_EVENTO", nullable = false)
    private OffsetDateTime fechaEvento;

    @PrePersist
    void prePersist() {
        if (fechaEvento == null) {
            fechaEvento = OffsetDateTime.now();
        }
    }
}
