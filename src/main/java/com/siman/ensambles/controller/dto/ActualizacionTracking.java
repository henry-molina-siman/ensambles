package com.siman.ensambles.controller.dto;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import java.time.OffsetDateTime;
import org.springframework.format.annotation.DateTimeFormat;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * ActualizacionTracking
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-06-30T15:50:44.606542100-06:00[America/El_Salvador]", comments = "Generator version: 7.10.0")
public class ActualizacionTracking {

  private String sku;

  /**
   * ⚠ \"retornada\" sin flujo de negocio definido — fuera de alcance Fase 1. 
   */
  public enum EstadoEnum {
    CREADA("creada"),
    
    ALISTADA("alistada"),
    
    DESPACHADA("despachada"),
    
    ENTREGADA("entregada"),
    
    RETORNADA("retornada");

    private String value;

    EstadoEnum(String value) {
      this.value = value;
    }

    @JsonValue
    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static EstadoEnum fromValue(String value) {
      for (EstadoEnum b : EstadoEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }

  private EstadoEnum estado;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private OffsetDateTime fechaReal;

  public ActualizacionTracking() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public ActualizacionTracking(EstadoEnum estado) {
    this.estado = estado;
  }

  public ActualizacionTracking sku(String sku) {
    this.sku = sku;
    return this;
  }

  /**
   * Opcional. Si se omite, la actualización aplica a todos los skus registrados bajo este externorderkey (fan-out). 
   * @return sku
   */
  @Size(max = 50) 
  @JsonProperty("sku")
  public String getSku() {
    return sku;
  }

  public void setSku(String sku) {
    this.sku = sku;
  }

  public ActualizacionTracking estado(EstadoEnum estado) {
    this.estado = estado;
    return this;
  }

  /**
   * ⚠ \"retornada\" sin flujo de negocio definido — fuera de alcance Fase 1. 
   * @return estado
   */
  @NotNull 
  @JsonProperty("estado")
  public EstadoEnum getEstado() {
    return estado;
  }

  public void setEstado(EstadoEnum estado) {
    this.estado = estado;
  }

  public ActualizacionTracking fechaReal(OffsetDateTime fechaReal) {
    this.fechaReal = fechaReal;
    return this;
  }

  /**
   * Fecha real del evento (despacho o entrega), si aplica
   * @return fechaReal
   */
  @Valid 
  @JsonProperty("fechaReal")
  public OffsetDateTime getFechaReal() {
    return fechaReal;
  }

  public void setFechaReal(OffsetDateTime fechaReal) {
    this.fechaReal = fechaReal;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ActualizacionTracking actualizacionTracking = (ActualizacionTracking) o;
    return Objects.equals(this.sku, actualizacionTracking.sku) &&
        Objects.equals(this.estado, actualizacionTracking.estado) &&
        Objects.equals(this.fechaReal, actualizacionTracking.fechaReal);
  }

  @Override
  public int hashCode() {
    return Objects.hash(sku, estado, fechaReal);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ActualizacionTracking {\n");
    sb.append("    sku: ").append(toIndentedString(sku)).append("\n");
    sb.append("    estado: ").append(toIndentedString(estado)).append("\n");
    sb.append("    fechaReal: ").append(toIndentedString(fechaReal)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}

