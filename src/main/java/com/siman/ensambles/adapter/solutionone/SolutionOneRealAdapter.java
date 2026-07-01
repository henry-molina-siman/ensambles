package com.siman.ensambles.adapter.solutionone;

import com.siman.ensambles.adapter.PartnerEnsambleAdapter;
import com.siman.ensambles.adapter.ResultadoEnvio;
import com.siman.ensambles.config.EnsambleProperties;
import com.siman.ensambles.domain.SolicitudEnsamble;

/**
 * ensamble.adapter.modo=real. Pendiente #3 (SPEC.md §6): credenciales y
 * ambiente sandbox de Solution One. La configuración ya está completamente
 * cableada (auth JWT, upload, política de reintentos) para que activar este
 * adapter sea solo implementar el cliente HTTP, sin tocar el resto del módulo.
 */
public class SolutionOneRealAdapter implements PartnerEnsambleAdapter {

    private final EnsambleProperties.Adapter.SolutionOne config;

    public SolutionOneRealAdapter(EnsambleProperties.Adapter.SolutionOne config) {
        this.config = config;
    }

    @Override
    public ResultadoEnvio crear(SolicitudEnsamble solicitud) {
        throw new UnsupportedOperationException(
                "Adapter real de Solution One no implementado - pendiente #3 SPEC.md §6 (credenciales/sandbox). base-url=" + config.baseUrl());
    }

    @Override
    public ResultadoEnvio actualizar(SolicitudEnsamble solicitud) {
        throw new UnsupportedOperationException(
                "Adapter real de Solution One no implementado - pendiente #3 SPEC.md §6 (credenciales/sandbox). base-url=" + config.baseUrl());
    }
}
