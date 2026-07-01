package com.siman.ensambles.adapter;

import com.siman.ensambles.domain.SolicitudEnsamble;

/**
 * Interfaz partner-agnóstica. Reemplazar UnoGroup/Solution One = escribir un
 * nuevo paquete adapter.&lt;nuevopartner&gt; e intercambiar el @Bean - sin tocar
 * controller, service, repository ni domain (SPEC.md §2).
 */
public interface PartnerEnsambleAdapter {

    ResultadoEnvio crear(SolicitudEnsamble solicitud);

    ResultadoEnvio actualizar(SolicitudEnsamble solicitud);
}
