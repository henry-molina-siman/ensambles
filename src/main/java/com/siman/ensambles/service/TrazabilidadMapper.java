package com.siman.ensambles.service;

import com.siman.ensambles.controller.dto.EstadoSolicitudesSubOrdenesInner;
import com.siman.ensambles.controller.dto.RespuestaAceptada;
import com.siman.ensambles.domain.SolicitudEnsamble;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

/**
 * Domain <-> DTOs generados por openapi-generator. El mapeo de los 4 enums
 * (Flujo/EstadoInterno/TrackingStatus) es automático: MapStruct mapea por
 * nombre de constante, y los nombres coinciden 1:1 entre el dominio y los
 * enums anidados generados.
 */
@Mapper(componentModel = "spring")
public interface TrazabilidadMapper {

    RespuestaAceptada toRespuestaAceptada(SolicitudEnsamble solicitud);

    @Mapping(target = "ultimaActualizacion", source = "fechaActualizacion")
    EstadoSolicitudesSubOrdenesInner toSubOrden(SolicitudEnsamble solicitud);

    List<EstadoSolicitudesSubOrdenesInner> toSubOrdenes(List<SolicitudEnsamble> solicitudes);
}
