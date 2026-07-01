package com.siman.ensambles.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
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

/**
 * Cola de reintentos para subidas fallidas a Solution One. Máx. 5 intentos
 * (backoff 1s,2s,4s,8s,16s) según PTI-IRRIS-16. No consumida todavía -
 * el job @Scheduled de reintento es Fase 1 completa, no scaffolding.
 */
@Entity
@Table(name = "SOLICITUD_REINTENTO")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SolicitudReintento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "SOLICITUD_ID", nullable = false)
    private SolicitudEnsamble solicitud;

    @Column(name = "INTENTO_NUM", nullable = false)
    @Builder.Default
    private Integer intentoNum = 1;

    @Column(name = "ULTIMO_CODIGO_HTTP")
    private Integer ultimoCodigoHttp;

    @Column(name = "ULTIMO_ERROR", length = 500)
    private String ultimoError;

    @Column(name = "PROXIMO_INTENTO")
    private OffsetDateTime proximoIntento;

    // columnDefinition explícito: la columna real es CHAR(1), pero el mapeo
    // por defecto de Hibernate para un atributo String/Boolean es VARCHAR -
    // sin esto, ddl-auto=validate falla (esperado vs encontrado en tipo de columna).
    @Convert(converter = SiNoConverter.class)
    @Column(name = "AGOTADO", columnDefinition = "CHAR(1)", nullable = false)
    @Builder.Default
    private Boolean agotado = false;

    @Column(name = "FECHA_CREACION", nullable = false)
    private OffsetDateTime fechaCreacion;

    @PrePersist
    void prePersist() {
        if (fechaCreacion == null) {
            fechaCreacion = OffsetDateTime.now();
        }
    }
}
