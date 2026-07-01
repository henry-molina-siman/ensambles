package com.siman.ensambles.controller.dto;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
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
 * EstadoSolicitudesSubOrdenesInner
 */

@JsonTypeName("EstadoSolicitudes_subOrdenes_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-06-30T15:50:44.606542100-06:00[America/El_Salvador]", comments = "Generator version: 7.10.0")
public class EstadoSolicitudesSubOrdenesInner {

  private String sku;

  /**
   * Gets or Sets flujo
   */
  public enum FlujoEnum {
    ASSE("ASSE"),
    
    ENSA("ENSA"),
    
    CARM("CARM"),
    
    TARM("TARM"),
    
    DARM("DARM");

    private String value;

    FlujoEnum(String value) {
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
    public static FlujoEnum fromValue(String value) {
      for (FlujoEnum b : FlujoEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }

  private FlujoEnum flujo;

  /**
   * Gets or Sets estadoInterno
   */
  public enum EstadoInternoEnum {
    RECIBIDA("RECIBIDA"),
    
    EN_PROCESO("EN_PROCESO"),
    
    ENVIADA_PARTNER("ENVIADA_PARTNER"),
    
    ACEPTADA_PARTNER("ACEPTADA_PARTNER"),
    
    RECHAZADA_PARTNER("RECHAZADA_PARTNER");

    private String value;

    EstadoInternoEnum(String value) {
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
    public static EstadoInternoEnum fromValue(String value) {
      for (EstadoInternoEnum b : EstadoInternoEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }

  private EstadoInternoEnum estadoInterno;

  /**
   * Gets or Sets trackingStatus
   */
  public enum TrackingStatusEnum {
    CREADA("creada"),
    
    ALISTADA("alistada"),
    
    DESPACHADA("despachada"),
    
    ENTREGADA("entregada"),
    
    RETORNADA("retornada");

    private String value;

    TrackingStatusEnum(String value) {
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
    public static TrackingStatusEnum fromValue(String value) {
      for (TrackingStatusEnum b : TrackingStatusEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }

  private TrackingStatusEnum trackingStatus;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private OffsetDateTime ultimaActualizacion;

  public EstadoSolicitudesSubOrdenesInner sku(String sku) {
    this.sku = sku;
    return this;
  }

  /**
   * Get sku
   * @return sku
   */
  
  @JsonProperty("sku")
  public String getSku() {
    return sku;
  }

  public void setSku(String sku) {
    this.sku = sku;
  }

  public EstadoSolicitudesSubOrdenesInner flujo(FlujoEnum flujo) {
    this.flujo = flujo;
    return this;
  }

  /**
   * Get flujo
   * @return flujo
   */
  
  @JsonProperty("flujo")
  public FlujoEnum getFlujo() {
    return flujo;
  }

  public void setFlujo(FlujoEnum flujo) {
    this.flujo = flujo;
  }

  public EstadoSolicitudesSubOrdenesInner estadoInterno(EstadoInternoEnum estadoInterno) {
    this.estadoInterno = estadoInterno;
    return this;
  }

  /**
   * Get estadoInterno
   * @return estadoInterno
   */
  
  @JsonProperty("estadoInterno")
  public EstadoInternoEnum getEstadoInterno() {
    return estadoInterno;
  }

  public void setEstadoInterno(EstadoInternoEnum estadoInterno) {
    this.estadoInterno = estadoInterno;
  }

  public EstadoSolicitudesSubOrdenesInner trackingStatus(TrackingStatusEnum trackingStatus) {
    this.trackingStatus = trackingStatus;
    return this;
  }

  /**
   * Get trackingStatus
   * @return trackingStatus
   */
  
  @JsonProperty("trackingStatus")
  public TrackingStatusEnum getTrackingStatus() {
    return trackingStatus;
  }

  public void setTrackingStatus(TrackingStatusEnum trackingStatus) {
    this.trackingStatus = trackingStatus;
  }

  public EstadoSolicitudesSubOrdenesInner ultimaActualizacion(OffsetDateTime ultimaActualizacion) {
    this.ultimaActualizacion = ultimaActualizacion;
    return this;
  }

  /**
   * Get ultimaActualizacion
   * @return ultimaActualizacion
   */
  @Valid 
  @JsonProperty("ultimaActualizacion")
  public OffsetDateTime getUltimaActualizacion() {
    return ultimaActualizacion;
  }

  public void setUltimaActualizacion(OffsetDateTime ultimaActualizacion) {
    this.ultimaActualizacion = ultimaActualizacion;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    EstadoSolicitudesSubOrdenesInner estadoSolicitudesSubOrdenesInner = (EstadoSolicitudesSubOrdenesInner) o;
    return Objects.equals(this.sku, estadoSolicitudesSubOrdenesInner.sku) &&
        Objects.equals(this.flujo, estadoSolicitudesSubOrdenesInner.flujo) &&
        Objects.equals(this.estadoInterno, estadoSolicitudesSubOrdenesInner.estadoInterno) &&
        Objects.equals(this.trackingStatus, estadoSolicitudesSubOrdenesInner.trackingStatus) &&
        Objects.equals(this.ultimaActualizacion, estadoSolicitudesSubOrdenesInner.ultimaActualizacion);
  }

  @Override
  public int hashCode() {
    return Objects.hash(sku, flujo, estadoInterno, trackingStatus, ultimaActualizacion);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class EstadoSolicitudesSubOrdenesInner {\n");
    sb.append("    sku: ").append(toIndentedString(sku)).append("\n");
    sb.append("    flujo: ").append(toIndentedString(flujo)).append("\n");
    sb.append("    estadoInterno: ").append(toIndentedString(estadoInterno)).append("\n");
    sb.append("    trackingStatus: ").append(toIndentedString(trackingStatus)).append("\n");
    sb.append("    ultimaActualizacion: ").append(toIndentedString(ultimaActualizacion)).append("\n");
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

