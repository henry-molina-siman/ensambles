package com.siman.ensambles.controller.api;

import com.siman.ensambles.controller.dto.ActualizacionTracking;
import com.siman.ensambles.controller.dto.RespuestaAceptada;
import com.siman.ensambles.controller.dto.SolicitudArmadoDomicilioCreate;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.NativeWebRequest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.util.Optional;
import jakarta.annotation.Generated;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-06-30T15:50:44.606542100-06:00[America/El_Salvador]", comments = "Generator version: 7.10.0")
@Validated
public interface GuiasCarmApi {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * PATCH /guias/carm/{externorderkey} : Actualizar estado de solicitud(es) CARM
     * Disparado por confirmación de guía entregada (Beetrack).
     *
     * @param externorderkey ID de orden en el sistema de origen (Siman) — campo nativo de Infor WMS (required)
     * @param actualizacionTracking  (required)
     * @return Solicitud aceptada para procesamiento asíncrono. No implica que el partner (UnoGroup) ya la haya recibido o validado — ver sección de confirmación de aceptación/rechazo en el documento de diseño.  (status code 202)
     *         or La solicitud no cumple las validaciones del contrato (campos faltantes, formato inválido) (status code 400)
     *         or No existe ninguna sub-orden registrada bajo este externorderkey (y/o sku). Puede ser una condición de carrera transitoria (create aún no procesado por el worker) — el cliente debería reintentar antes de asumir error real.  (status code 404)
     *         or El estado solicitado no es una transición válida desde el estado actual de la sub-orden (ej. retroceder de \&quot;entregada\&quot; a \&quot;despachada\&quot;).  (status code 409)
     */
    @RequestMapping(
        method = RequestMethod.PATCH,
        value = "/guias/carm/{externorderkey}",
        produces = { "application/json" },
        consumes = { "application/json" }
    )
    
    default ResponseEntity<RespuestaAceptada> actualizarSolicitudGuiasCarm(
        @Size(max = 32)  @PathVariable("externorderkey") String externorderkey,
         @Valid @RequestBody ActualizacionTracking actualizacionTracking
    ) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"externorderkey\" : \"externorderkey\", \"estadoInterno\" : \"RECIBIDA\", \"sku\" : \"sku\" }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"codigo\" : \"codigo\", \"mensaje\" : \"mensaje\" }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"codigo\" : \"codigo\", \"mensaje\" : \"mensaje\" }";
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


    /**
     * POST /guias/carm : Crear solicitud de armado en domicilio (CARM) desde guía manual
     * Disparado cuando el operador marca \&quot;¿requiere ensamble?\&quot; &#x3D; Sí en la guía de Retiro y Entrega. Se asume siempre tipo armado/domicilio. Se genera una solicitud por cada ítem de la guía. 
     *
     * @param solicitudArmadoDomicilioCreate  (required)
     * @return Solicitud aceptada para procesamiento asíncrono. No implica que el partner (UnoGroup) ya la haya recibido o validado — ver sección de confirmación de aceptación/rechazo en el documento de diseño.  (status code 202)
     *         or La solicitud no cumple las validaciones del contrato (campos faltantes, formato inválido) (status code 400)
     *         or Ya existe una sub-orden con este externorderkey + sku. La solicitud se considera duplicada y no se vuelve a crear (idempotencia de creación).  (status code 409)
     */
    @RequestMapping(
        method = RequestMethod.POST,
        value = "/guias/carm",
        produces = { "application/json" },
        consumes = { "application/json" }
    )
    
    default ResponseEntity<RespuestaAceptada> crearSolicitudGuiasCarm(
         @Valid @RequestBody SolicitudArmadoDomicilioCreate solicitudArmadoDomicilioCreate
    ) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"externorderkey\" : \"externorderkey\", \"estadoInterno\" : \"RECIBIDA\", \"sku\" : \"sku\" }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"codigo\" : \"codigo\", \"mensaje\" : \"mensaje\" }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"externorderkey\" : \"externorderkey\", \"estadoInterno\" : \"RECIBIDA\", \"sku\" : \"sku\" }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}
