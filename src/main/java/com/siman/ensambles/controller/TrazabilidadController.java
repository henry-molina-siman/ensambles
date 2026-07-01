package com.siman.ensambles.controller;

import com.siman.ensambles.controller.api.TrazabilidadApi;
import com.siman.ensambles.controller.dto.EstadoSolicitudes;
import com.siman.ensambles.service.SolicitudEnsambleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TrazabilidadController implements TrazabilidadApi {

    private final SolicitudEnsambleService service;

    public TrazabilidadController(SolicitudEnsambleService service) {
        this.service = service;
    }

    @Override
    public ResponseEntity<EstadoSolicitudes> consultarSolicitudes(String externorderkey) {
        return ResponseEntity.ok(service.consultar(externorderkey));
    }
}
