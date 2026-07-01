package com.siman.ensambles.adapter.solutionone;

import com.siman.ensambles.adapter.PartnerEnsambleAdapter;
import com.siman.ensambles.adapter.ResultadoEnvio;
import com.siman.ensambles.adapter.solutionone.dto.SolutionOneArchivoDTO;
import com.siman.ensambles.config.EnsambleProperties;
import com.siman.ensambles.domain.SolicitudEnsamble;
import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * ensamble.adapter.modo=stub (default): escribe el archivo generado en disco
 * local en vez de llamar a data.solution1.us (SPEC.md §2.3).
 */
@Slf4j
public class SolutionOneStubAdapter implements PartnerEnsambleAdapter {

    private final EnsambleProperties.Adapter.Stub config;
    private final ObjectMapper objectMapper;
    private final SolutionOneMapper mapper;

    public SolutionOneStubAdapter(EnsambleProperties.Adapter.Stub config, ObjectMapper objectMapper, SolutionOneMapper mapper) {
        this.config = config;
        this.objectMapper = objectMapper;
        this.mapper = mapper;
    }

    @Override
    public ResultadoEnvio crear(SolicitudEnsamble solicitud) {
        return escribirArchivo(solicitud);
    }

    @Override
    public ResultadoEnvio actualizar(SolicitudEnsamble solicitud) {
        return escribirArchivo(solicitud);
    }

    private ResultadoEnvio escribirArchivo(SolicitudEnsamble solicitud) {
        SolutionOneArchivoDTO archivo = mapper.toArchivo(solicitud);
        try {
            Path directorio = Path.of(config.directorioSalida());
            Files.createDirectories(directorio);
            String nombreArchivo = solicitud.getExternorderkey() + "_" + solicitud.getSku() + ".json";
            Path destino = directorio.resolve(nombreArchivo);
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(destino.toFile(), archivo);
            log.info("Adapter stub: archivo escrito externorderkey={} sku={} ruta={}",
                    solicitud.getExternorderkey(), solicitud.getSku(), destino);
            return new ResultadoEnvio(true, 200, "Escrito en modo stub", destino.toString());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
