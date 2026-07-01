package com.siman.ensambles.adapter.solutionone.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Forma mínima del archivo que sube el adapter a Solution One (PTI-IRRIS-16).
 * Solo los campos respaldados por columnas reales de SOLICITUD_ENSAMBLE -
 * los datos de cliente/ubicación viven sin desglosar en PAYLOAD_ORIGEN (CLOB),
 * así que mapearlos a customer_* / customer_location_* requiere primero
 * resolver cuál de los dos nombres usa el contrato real (SPEC.md §1 §8 /
 * §6 pendiente #4). Ese mapeo campo a campo es Fase 2, no scaffolding.
 *
 * ⚠ Pendiente de confirmar con UnoGroup antes del adapter "real":
 *   - customer_location_* vs customer_*
 *   - longitud real de external_reference (32 vs 50)
 *   - estructura real de carpetas/ruta
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SolutionOneArchivoDTO {

    @JsonProperty("external_reference")
    private String externalReference;

    @JsonProperty("sku")
    private String sku;

    @JsonProperty("tracking_status")
    private String trackingStatus;
}
