package com.siman.ensambles.controller.dto;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * DatosUbicacion
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-06-30T15:50:44.606542100-06:00[America/El_Salvador]", comments = "Generator version: 7.10.0")
public class DatosUbicacion {

  private String caddress1;

  private String ccity;

  private String cstate;

  private Float extUdfStr1;

  private Float extUdfStr2;

  public DatosUbicacion() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public DatosUbicacion(String caddress1, String ccity, String cstate) {
    this.caddress1 = caddress1;
    this.ccity = ccity;
    this.cstate = cstate;
  }

  public DatosUbicacion caddress1(String caddress1) {
    this.caddress1 = caddress1;
    return this;
  }

  /**
   * Dirección concatenada
   * @return caddress1
   */
  @NotNull @Size(max = 250) 
  @JsonProperty("caddress1")
  public String getCaddress1() {
    return caddress1;
  }

  public void setCaddress1(String caddress1) {
    this.caddress1 = caddress1;
  }

  public DatosUbicacion ccity(String ccity) {
    this.ccity = ccity;
    return this;
  }

  /**
   * Get ccity
   * @return ccity
   */
  @NotNull @Size(max = 50) 
  @JsonProperty("ccity")
  public String getCcity() {
    return ccity;
  }

  public void setCcity(String ccity) {
    this.ccity = ccity;
  }

  public DatosUbicacion cstate(String cstate) {
    this.cstate = cstate;
    return this;
  }

  /**
   * Departamento/Estado
   * @return cstate
   */
  @NotNull @Size(max = 50) 
  @JsonProperty("cstate")
  public String getCstate() {
    return cstate;
  }

  public void setCstate(String cstate) {
    this.cstate = cstate;
  }

  public DatosUbicacion extUdfStr1(Float extUdfStr1) {
    this.extUdfStr1 = extUdfStr1;
    return this;
  }

  /**
   * Latitud
   * @return extUdfStr1
   */
  
  @JsonProperty("extUdfStr1")
  public Float getExtUdfStr1() {
    return extUdfStr1;
  }

  public void setExtUdfStr1(Float extUdfStr1) {
    this.extUdfStr1 = extUdfStr1;
  }

  public DatosUbicacion extUdfStr2(Float extUdfStr2) {
    this.extUdfStr2 = extUdfStr2;
    return this;
  }

  /**
   * Longitud
   * @return extUdfStr2
   */
  
  @JsonProperty("extUdfStr2")
  public Float getExtUdfStr2() {
    return extUdfStr2;
  }

  public void setExtUdfStr2(Float extUdfStr2) {
    this.extUdfStr2 = extUdfStr2;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DatosUbicacion datosUbicacion = (DatosUbicacion) o;
    return Objects.equals(this.caddress1, datosUbicacion.caddress1) &&
        Objects.equals(this.ccity, datosUbicacion.ccity) &&
        Objects.equals(this.cstate, datosUbicacion.cstate) &&
        Objects.equals(this.extUdfStr1, datosUbicacion.extUdfStr1) &&
        Objects.equals(this.extUdfStr2, datosUbicacion.extUdfStr2);
  }

  @Override
  public int hashCode() {
    return Objects.hash(caddress1, ccity, cstate, extUdfStr1, extUdfStr2);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DatosUbicacion {\n");
    sb.append("    caddress1: ").append(toIndentedString(caddress1)).append("\n");
    sb.append("    ccity: ").append(toIndentedString(ccity)).append("\n");
    sb.append("    cstate: ").append(toIndentedString(cstate)).append("\n");
    sb.append("    extUdfStr1: ").append(toIndentedString(extUdfStr1)).append("\n");
    sb.append("    extUdfStr2: ").append(toIndentedString(extUdfStr2)).append("\n");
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

