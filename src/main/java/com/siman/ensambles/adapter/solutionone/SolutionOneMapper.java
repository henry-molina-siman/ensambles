package com.siman.ensambles.adapter.solutionone;

import com.siman.ensambles.adapter.solutionone.dto.SolutionOneArchivoDTO;
import com.siman.ensambles.domain.SolicitudEnsamble;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SolutionOneMapper {

    @Mapping(target = "externalReference", source = "externorderkey")
    @Mapping(target = "trackingStatus", expression = "java(solicitud.getTrackingStatus().name().toLowerCase(java.util.Locale.ROOT))")
    SolutionOneArchivoDTO toArchivo(SolicitudEnsamble solicitud);
}
