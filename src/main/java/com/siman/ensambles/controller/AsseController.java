package com.siman.ensambles.controller;

import com.siman.ensambles.controller.api.WmsAsseApi;
import com.siman.ensambles.controller.dto.RespuestaAceptada;
import com.siman.ensambles.controller.dto.SolicitudArmadoDomicilioCreate;
import com.siman.ensambles.domain.FlujoEnsamble;
import com.siman.ensambles.service.SolicitudEnsambleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AsseController implements WmsAsseApi {

    private final SolicitudEnsambleService service;

    public AsseController(SolicitudEnsambleService service) {
        this.service = service;
    }

    // PATCH actualizarSolicitudWmsAsse: intencionalmente NO sobrescrito.
    // Cae al default generado => 501 Not Implemented. Fan-out / máquina de
    // estados quedan fuera de alcance del scaffolding de Fase 1.

    @Override
    public ResponseEntity<RespuestaAceptada> crearSolicitudWmsAsse(SolicitudArmadoDomicilioCreate solicitudArmadoDomicilioCreate) {
        RespuestaAceptada body = service.crear(FlujoEnsamble.ASSE,
                solicitudArmadoDomicilioCreate.getExternorderkey(),
                solicitudArmadoDomicilioCreate.getSku(),
                solicitudArmadoDomicilioCreate);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(body);
    }
}
