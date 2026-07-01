package com.siman.ensambles.service;

import com.siman.ensambles.controller.dto.EstadoSolicitudes;
import com.siman.ensambles.controller.dto.RespuestaAceptada;
import com.siman.ensambles.domain.FlujoEnsamble;

public interface SolicitudEnsambleService {

    /**
     * Persiste la sub-orden y dispara la subida al partner.
     *
     * No implementa todavía (Fase 1 completa, no scaffolding):
     * traducción de conflicto de idempotencia a 409, ni worker asíncrono
     * (la llamada al adapter aquí es síncrona - SPEC.md §1 §5/§6).
     */
    RespuestaAceptada crear(FlujoEnsamble flujo, String externorderkey, String sku, Object payloadOrigen);

    /**
     * @throws SolicitudNoEncontradaException si no hay sub-órdenes bajo externorderkey
     */
    EstadoSolicitudes consultar(String externorderkey);
}
