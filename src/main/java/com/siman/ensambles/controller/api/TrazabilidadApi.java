package com.siman.ensambles.controller.api;

import com.siman.ensambles.controller.dto.Error;
import com.siman.ensambles.controller.dto.EstadoSolicitudes;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import jakarta.annotation.Generated;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-06-30T15:50:44.606542100-06:00[America/El_Salvador]", comments = "Generator version: 7.10.0")
@Validated
public interface TrazabilidadApi {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * GET /solicitudes/{externorderkey} : Consultar estado interno de todas las sub-órdenes de un pedido
     *
     * @param externorderkey ID de orden en el sistema de origen (Siman) — campo nativo de Infor WMS (required)
     * @return Estado actual de todas las sub-órdenes (por sku) bajo este externorderkey (status code 200)
     *         or No existe ninguna sub-orden registrada bajo este externorderkey (y/o sku). Puede ser una condición de carrera transitoria (create aún no procesado por el worker) — el cliente debería reintentar antes de asumir error real.  (status code 404)
     */
    @RequestMapping(
        method = RequestMethod.GET,
        value = "/solicitudes/{externorderkey}",
        produces = { "application/json" }
    )
    
    default ResponseEntity<EstadoSolicitudes> consultarSolicitudes(
        @Size(max = 32)  @PathVariable("externorderkey") String externorderkey
    ) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"externorderkey\" : \"externorderkey\", \"subOrdenes\" : [ { \"ultimaActualizacion\" : \"2000-01-23T04:56:07.000+00:00\", \"flujo\" : \"ASSE\", \"estadoInterno\" : \"RECIBIDA\", \"trackingStatus\" : \"creada\", \"sku\" : \"sku\" }, { \"ultimaActualizacion\" : \"2000-01-23T04:56:07.000+00:00\", \"flujo\" : \"ASSE\", \"estadoInterno\" : \"RECIBIDA\", \"trackingStatus\" : \"creada\", \"sku\" : \"sku\" } ] }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"codigo\" : \"codigo\", \"mensaje\" : \"mensaje\" }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}
