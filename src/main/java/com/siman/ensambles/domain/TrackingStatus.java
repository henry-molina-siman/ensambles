package com.siman.ensambles.domain;

/**
 * Valores persistidos en BD y expuestos en el contrato OpenAPI son lowercase
 * (creada, alistada...) - ver {@link TrackingStatusConverter} para el mapeo.
 */
public enum TrackingStatus {
    CREADA,
    ALISTADA,
    DESPACHADA,
    ENTREGADA,
    RETORNADA
}
