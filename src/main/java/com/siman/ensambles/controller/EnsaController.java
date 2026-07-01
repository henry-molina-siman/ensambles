package com.siman.ensambles.controller;

import com.siman.ensambles.controller.api.WmsEnsaApi;
import com.siman.ensambles.controller.dto.RespuestaAceptada;
import com.siman.ensambles.controller.dto.SolicitudArmadoCDCreate;
import com.siman.ensambles.domain.FlujoEnsamble;
import com.siman.ensambles.service.SolicitudEnsambleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EnsaController implements WmsEnsaApi {

    private final SolicitudEnsambleService service;

    public EnsaController(SolicitudEnsambleService service) {
        this.service = service;
    }

    // PATCH actualizarSolicitudWmsEnsa: intencionalmente NO sobrescrito => 501.

    @Override
    public ResponseEntity<RespuestaAceptada> crearSolicitudWmsEnsa(SolicitudArmadoCDCreate solicitudArmadoCDCreate) {
        RespuestaAceptada body = service.crear(FlujoEnsamble.ENSA,
                solicitudArmadoCDCreate.getExternorderkey(),
                solicitudArmadoCDCreate.getSku(),
                solicitudArmadoCDCreate);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(body);
    }
}
