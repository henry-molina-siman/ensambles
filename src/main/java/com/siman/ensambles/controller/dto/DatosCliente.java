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
 * DatosCliente
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-06-30T15:50:44.606542100-06:00[America/El_Salvador]", comments = "Generator version: 7.10.0")
public class DatosCliente {

  private String bcompany;

  private String cphone1;

  private String cemail2;

  private Boolean extUdfStr8;

  public DatosCliente() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public DatosCliente(String bcompany, String cphone1, String cemail2) {
    this.bcompany = bcompany;
    this.cphone1 = cphone1;
    this.cemail2 = cemail2;
  }

  public DatosCliente bcompany(String bcompany) {
    this.bcompany = bcompany;
    return this;
  }

  /**
   * Nombre del cliente (campo nativo WMS)
   * @return bcompany
   */
  @NotNull @Size(max = 50) 
  @JsonProperty("bcompany")
  public String getBcompany() {
    return bcompany;
  }

  public void setBcompany(String bcompany) {
    this.bcompany = bcompany;
  }

  public DatosCliente cphone1(String cphone1) {
    this.cphone1 = cphone1;
    return this;
  }

  /**
   * Teléfono del cliente
   * @return cphone1
   */
  @NotNull @Size(max = 19) 
  @JsonProperty("cphone1")
  public String getCphone1() {
    return cphone1;
  }

  public void setCphone1(String cphone1) {
    this.cphone1 = cphone1;
  }

  public DatosCliente cemail2(String cemail2) {
    this.cemail2 = cemail2;
    return this;
  }

  /**
   * Get cemail2
   * @return cemail2
   */
  @NotNull @Size(max = 100) @jakarta.validation.constraints.Email 
  @JsonProperty("cemail2")
  public String getCemail2() {
    return cemail2;
  }

  public void setCemail2(String cemail2) {
    this.cemail2 = cemail2;
  }

  public DatosCliente extUdfStr8(Boolean extUdfStr8) {
    this.extUdfStr8 = extUdfStr8;
    return this;
  }

  /**
   * Indicador de cliente VIP
   * @return extUdfStr8
   */
  
  @JsonProperty("extUdfStr8")
  public Boolean getExtUdfStr8() {
    return extUdfStr8;
  }

  public void setExtUdfStr8(Boolean extUdfStr8) {
    this.extUdfStr8 = extUdfStr8;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DatosCliente datosCliente = (DatosCliente) o;
    return Objects.equals(this.bcompany, datosCliente.bcompany) &&
        Objects.equals(this.cphone1, datosCliente.cphone1) &&
        Objects.equals(this.cemail2, datosCliente.cemail2) &&
        Objects.equals(this.extUdfStr8, datosCliente.extUdfStr8);
  }

  @Override
  public int hashCode() {
    return Objects.hash(bcompany, cphone1, cemail2, extUdfStr8);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DatosCliente {\n");
    sb.append("    bcompany: ").append(toIndentedString(bcompany)).append("\n");
    sb.append("    cphone1: ").append(toIndentedString(cphone1)).append("\n");
    sb.append("    cemail2: ").append(toIndentedString(cemail2)).append("\n");
    sb.append("    extUdfStr8: ").append(toIndentedString(extUdfStr8)).append("\n");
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

