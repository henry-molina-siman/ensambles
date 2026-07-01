package com.siman.ensambles.service;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class SolicitudNoEncontradaException extends RuntimeException {

    public SolicitudNoEncontradaException(String externorderkey) {
        super("No existe ninguna sub-orden registrada bajo externorderkey=" + externorderkey);
    }
}
