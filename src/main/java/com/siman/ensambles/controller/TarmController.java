package com.siman.ensambles.controller;

import com.siman.ensambles.controller.api.GuiasTarmApi;
import com.siman.ensambles.controller.dto.RespuestaAceptada;
import com.siman.ensambles.controller.dto.SolicitudArmadoTiendaCreate;
import com.siman.ensambles.domain.FlujoEnsamble;
import com.siman.ensambles.service.SolicitudEnsambleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TarmController implements GuiasTarmApi {

    private final SolicitudEnsambleService service;

    public TarmController(SolicitudEnsambleService service) {
        this.service = service;
    }

    // PATCH actualizarSolicitudGuiasTarm: intencionalmente NO sobrescrito => 501.
    // También pendiente: tracking_status de cierre sin Beetrack no definido
    // (SPEC.md §6 pendiente #6) - razón adicional para no implementarlo aún.

    @Override
    public ResponseEntity<RespuestaAceptada> crearSolicitudGuiasTarm(SolicitudArmadoTiendaCreate solicitudArmadoTiendaCreate) {
        RespuestaAceptada body = service.crear(FlujoEnsamble.TARM,
                solicitudArmadoTiendaCreate.getExternorderkey(),
                solicitudArmadoTiendaCreate.getSku(),
                solicitudArmadoTiendaCreate);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(body);
    }
}
