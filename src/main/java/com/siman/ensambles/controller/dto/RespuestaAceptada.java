package com.siman.ensambles.controller.dto;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * RespuestaAceptada
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-06-30T15:50:44.606542100-06:00[America/El_Salvador]", comments = "Generator version: 7.10.0")
public class RespuestaAceptada {

  private String externorderkey;

  private String sku;

  /**
   * Estado interno del módulo, no confundir con tracking_status del partner. ACEPTADA_PARTNER / RECHAZADA_PARTNER dependen del mecanismo de confirmación aún no definido con UnoGroup. 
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

  public RespuestaAceptada externorderkey(String externorderkey) {
    this.externorderkey = externorderkey;
    return this;
  }

  /**
   * Get externorderkey
   * @return externorderkey
   */
  
  @JsonProperty("externorderkey")
  public String getExternorderkey() {
    return externorderkey;
  }

  public void setExternorderkey(String externorderkey) {
    this.externorderkey = externorderkey;
  }

  public RespuestaAceptada sku(String sku) {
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

  public RespuestaAceptada estadoInterno(EstadoInternoEnum estadoInterno) {
    this.estadoInterno = estadoInterno;
    return this;
  }

  /**
   * Estado interno del módulo, no confundir con tracking_status del partner. ACEPTADA_PARTNER / RECHAZADA_PARTNER dependen del mecanismo de confirmación aún no definido con UnoGroup. 
   * @return estadoInterno
   */
  
  @JsonProperty("estadoInterno")
  public EstadoInternoEnum getEstadoInterno() {
    return estadoInterno;
  }

  public void setEstadoInterno(EstadoInternoEnum estadoInterno) {
    this.estadoInterno = estadoInterno;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RespuestaAceptada respuestaAceptada = (RespuestaAceptada) o;
    return Objects.equals(this.externorderkey, respuestaAceptada.externorderkey) &&
        Objects.equals(this.sku, respuestaAceptada.sku) &&
        Objects.equals(this.estadoInterno, respuestaAceptada.estadoInterno);
  }

  @Override
  public int hashCode() {
    return Objects.hash(externorderkey, sku, estadoInterno);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RespuestaAceptada {\n");
    sb.append("    externorderkey: ").append(toIndentedString(externorderkey)).append("\n");
    sb.append("    sku: ").append(toIndentedString(sku)).append("\n");
    sb.append("    estadoInterno: ").append(toIndentedString(estadoInterno)).append("\n");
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

