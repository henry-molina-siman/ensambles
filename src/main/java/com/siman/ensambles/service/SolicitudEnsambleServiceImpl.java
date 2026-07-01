package com.siman.ensambles.service;

import com.siman.ensambles.adapter.PartnerEnsambleAdapter;
import com.siman.ensambles.controller.dto.EstadoSolicitudes;
import com.siman.ensambles.controller.dto.RespuestaAceptada;
import com.siman.ensambles.domain.FlujoEnsamble;
import com.siman.ensambles.domain.SolicitudEnsamble;
import com.siman.ensambles.repository.SolicitudEnsambleRepository;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@Service
public class SolicitudEnsambleServiceImpl implements SolicitudEnsambleService {

    private final SolicitudEnsambleRepository repository;
    private final PartnerEnsambleAdapter partnerEnsambleAdapter;
    private final TrazabilidadMapper trazabilidadMapper;
    private final ObjectMapper objectMapper;

    public SolicitudEnsambleServiceImpl(SolicitudEnsambleRepository repository,
                                         PartnerEnsambleAdapter partnerEnsambleAdapter,
                                         TrazabilidadMapper trazabilidadMapper,
                                         ObjectMapper objectMapper) {
        this.repository = repository;
        this.partnerEnsambleAdapter = partnerEnsambleAdapter;
        this.trazabilidadMapper = trazabilidadMapper;
        this.objectMapper = objectMapper;
    }

    @Override
    public RespuestaAceptada crear(FlujoEnsamble flujo, String externorderkey, String sku, Object payloadOrigen) {
        // Jackson 3's ObjectMapper#writeValueAsString throws an unchecked
        // JacksonException, no try/catch needed.
        String payloadJson = objectMapper.writeValueAsString(payloadOrigen);

        // TODO Fase 1 completa: capturar DataIntegrityViolationException de
        // UQ_SOLICITUD_EXTKEY_SKU y traducirla a 409 (SPEC.md §1 §6 / §2.2)
        SolicitudEnsamble entidad = SolicitudEnsamble.builder()
                .externorderkey(externorderkey)
                .sku(sku)
                .flujo(flujo)
                .payloadOrigen(payloadJson)
                .build();
        SolicitudEnsamble guardada = repository.save(entidad);

        // TODO Fase 1 completa: mover a worker asíncrono tras 202 Accepted,
        // en vez de invocar el adapter inline (SPEC.md §1 §5)
        partnerEnsambleAdapter.crear(guardada);

        return trazabilidadMapper.toRespuestaAceptada(guardada);
    }

    @Override
    public EstadoSolicitudes consultar(String externorderkey) {
        List<SolicitudEnsamble> subOrdenes = repository.findByExternorderkey(externorderkey);
        if (subOrdenes.isEmpty()) {
            throw new SolicitudNoEncontradaException(externorderkey);
        }
        EstadoSolicitudes estadoSolicitudes = new EstadoSolicitudes();
        estadoSolicitudes.setExternorderkey(externorderkey);
        estadoSolicitudes.setSubOrdenes(trazabilidadMapper.toSubOrdenes(subOrdenes));
        return estadoSolicitudes;
    }
}
