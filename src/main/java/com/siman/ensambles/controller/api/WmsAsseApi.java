package com.siman.ensambles.controller.api;

import com.siman.ensambles.controller.dto.ActualizacionTracking;
import com.siman.ensambles.controller.dto.Error;
import com.siman.ensambles.controller.dto.RespuestaAceptada;
import com.siman.ensambles.controller.dto.SolicitudArmadoDomicilioCreate;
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
public interface WmsAsseApi {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * PATCH /wms/asse/{externorderkey} : Actualizar estado de solicitud(es) ASSE
     * Disparado por despacho (evento UP06) o por confirmación de entrega (notificación de Beetrack a WMS). Si no se especifica sku, aplica fan-out a todos los skus registrados bajo este externorderkey. 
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
        value = "/wms/asse/{externorderkey}",
        produces = { "application/json" },
        consumes = { "application/json" }
    )
    
    default ResponseEntity<RespuestaAceptada> actualizarSolicitudWmsAsse(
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
     * POST /wms/asse : Crear solicitud de armado en domicilio (ASSE) desde WMS
     * Disparado por el evento \&quot;Orden Created\&quot; de Infor WMS cuando detecta un ítem con ext_udf_str10 &#x3D; ASSE. 
     *
     * @param solicitudArmadoDomicilioCreate  (required)
     * @return Solicitud aceptada para procesamiento asíncrono. No implica que el partner (UnoGroup) ya la haya recibido o validado — ver sección de confirmación de aceptación/rechazo en el documento de diseño.  (status code 202)
     *         or La solicitud no cumple las validaciones del contrato (campos faltantes, formato inválido) (status code 400)
     *         or Ya existe una sub-orden con este externorderkey + sku. La solicitud se considera duplicada y no se vuelve a crear (idempotencia de creación).  (status code 409)
     */
    @RequestMapping(
        method = RequestMethod.POST,
        value = "/wms/asse",
        produces = { "application/json" },
        consumes = { "application/json" }
    )
    
    default ResponseEntity<RespuestaAceptada> crearSolicitudWmsAsse(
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
