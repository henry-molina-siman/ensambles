package com.siman.ensambles.controller;

import com.siman.ensambles.controller.api.GuiasDarmApi;
import com.siman.ensambles.controller.dto.RespuestaAceptada;
import com.siman.ensambles.controller.dto.SolicitudDesarmadoTiendaCreate;
import com.siman.ensambles.domain.FlujoEnsamble;
import com.siman.ensambles.service.SolicitudEnsambleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DarmController implements GuiasDarmApi {

    private final SolicitudEnsambleService service;

    public DarmController(SolicitudEnsambleService service) {
        this.service = service;
    }

    // PATCH actualizarSolicitudGuiasDarm: intencionalmente NO sobrescrito => 501.
    // Mismo pendiente que TARM (SPEC.md §6 pendiente #6).

    @Override
    public ResponseEntity<RespuestaAceptada> crearSolicitudGuiasDarm(SolicitudDesarmadoTiendaCreate solicitudDesarmadoTiendaCreate) {
        RespuestaAceptada body = service.crear(FlujoEnsamble.DARM,
                solicitudDesarmadoTiendaCreate.getExternorderkey(),
                solicitudDesarmadoTiendaCreate.getSku(),
                solicitudDesarmadoTiendaCreate);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(body);
    }
}
