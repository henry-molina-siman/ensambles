package com.siman.ensambles.repository;

import com.siman.ensambles.domain.EstadoInterno;
import com.siman.ensambles.domain.SolicitudReintento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.OffsetDateTime;
import java.util.List;

public interface SolicitudReintentoRepository extends JpaRepository<SolicitudReintento, Long> {

    /**
     * Candidatos a reintento para el job @Scheduled (no consumido todavía -
     * Fase 1 completa, no scaffolding). Atraviesa la relación hacia
     * SolicitudEnsamble.estadoInterno via "solicitud_EstadoInterno".
     */
    List<SolicitudReintento> findBySolicitud_EstadoInternoAndProximoIntentoLessThanEqualAndAgotadoFalse(
            EstadoInterno estadoInterno, OffsetDateTime proximoIntento);
}
