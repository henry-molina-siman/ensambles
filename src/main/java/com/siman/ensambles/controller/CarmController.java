package com.siman.ensambles.controller;

import com.siman.ensambles.controller.api.GuiasCarmApi;
import com.siman.ensambles.controller.dto.RespuestaAceptada;
import com.siman.ensambles.controller.dto.SolicitudArmadoDomicilioCreate;
import com.siman.ensambles.domain.FlujoEnsamble;
import com.siman.ensambles.service.SolicitudEnsambleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CarmController implements GuiasCarmApi {

    private final SolicitudEnsambleService service;

    public CarmController(SolicitudEnsambleService service) {
        this.service = service;
    }

    // PATCH actualizarSolicitudGuiasCarm: intencionalmente NO sobrescrito => 501.

    @Override
    public ResponseEntity<RespuestaAceptada> crearSolicitudGuiasCarm(SolicitudArmadoDomicilioCreate solicitudArmadoDomicilioCreate) {
        RespuestaAceptada body = service.crear(FlujoEnsamble.CARM,
                solicitudArmadoDomicilioCreate.getExternorderkey(),
                solicitudArmadoDomicilioCreate.getSku(),
                solicitudArmadoDomicilioCreate);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(body);
    }
}
