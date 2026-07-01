package com.siman.ensambles.controller.dto;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.time.OffsetDateTime;
import org.springframework.format.annotation.DateTimeFormat;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * Payload para ENSA — sin datos de cliente/ubicación (servicio en CD, no en domicilio)
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-06-30T15:50:44.606542100-06:00[America/El_Salvador]", comments = "Generator version: 7.10.0")
public class SolicitudArmadoCDCreate {

  private String sku;

  private String extUdfStr4;

  private String extUdfStr3;

  private String skuDescripcion;

  private Integer originalqty;

  private String externorderkey;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private OffsetDateTime adddate;

  private String whseid;

  public SolicitudArmadoCDCreate() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public SolicitudArmadoCDCreate(String sku, String skuDescripcion, Integer originalqty, String externorderkey, OffsetDateTime adddate, String whseid) {
    this.sku = sku;
    this.skuDescripcion = skuDescripcion;
    this.originalqty = originalqty;
    this.externorderkey = externorderkey;
    this.adddate = adddate;
    this.whseid = whseid;
  }

  public SolicitudArmadoCDCreate sku(String sku) {
    this.sku = sku;
    return this;
  }

  /**
   * Get sku
   * @return sku
   */
  @NotNull @Size(max = 50) 
  @JsonProperty("sku")
  public String getSku() {
    return sku;
  }

  public void setSku(String sku) {
    this.sku = sku;
  }

  public SolicitudArmadoCDCreate extUdfStr4(String extUdfStr4) {
    this.extUdfStr4 = extUdfStr4;
    return this;
  }

  /**
   * Marca
   * @return extUdfStr4
   */
  @Size(max = 50) 
  @JsonProperty("extUdfStr4")
  public String getExtUdfStr4() {
    return extUdfStr4;
  }

  public void setExtUdfStr4(String extUdfStr4) {
    this.extUdfStr4 = extUdfStr4;
  }

  public SolicitudArmadoCDCreate extUdfStr3(String extUdfStr3) {
    this.extUdfStr3 = extUdfStr3;
    return this;
  }

  /**
   * Categoría
   * @return extUdfStr3
   */
  @Size(max = 50) 
  @JsonProperty("extUdfStr3")
  public String getExtUdfStr3() {
    return extUdfStr3;
  }

  public void setExtUdfStr3(String extUdfStr3) {
    this.extUdfStr3 = extUdfStr3;
  }

  public SolicitudArmadoCDCreate skuDescripcion(String skuDescripcion) {
    this.skuDescripcion = skuDescripcion;
    return this;
  }

  /**
   * Get skuDescripcion
   * @return skuDescripcion
   */
  @NotNull @Size(max = 50) 
  @JsonProperty("skuDescripcion")
  public String getSkuDescripcion() {
    return skuDescripcion;
  }

  public void setSkuDescripcion(String skuDescripcion) {
    this.skuDescripcion = skuDescripcion;
  }

  public SolicitudArmadoCDCreate originalqty(Integer originalqty) {
    this.originalqty = originalqty;
    return this;
  }

  /**
   * Get originalqty
   * minimum: 1
   * @return originalqty
   */
  @NotNull @Min(1) 
  @JsonProperty("originalqty")
  public Integer getOriginalqty() {
    return originalqty;
  }

  public void setOriginalqty(Integer originalqty) {
    this.originalqty = originalqty;
  }

  public SolicitudArmadoCDCreate externorderkey(String externorderkey) {
    this.externorderkey = externorderkey;
    return this;
  }

  /**
   * Get externorderkey
   * @return externorderkey
   */
  @NotNull @Size(max = 32) 
  @JsonProperty("externorderkey")
  public String getExternorderkey() {
    return externorderkey;
  }

  public void setExternorderkey(String externorderkey) {
    this.externorderkey = externorderkey;
  }

  public SolicitudArmadoCDCreate adddate(OffsetDateTime adddate) {
    this.adddate = adddate;
    return this;
  }

  /**
   * Get adddate
   * @return adddate
   */
  @NotNull @Valid 
  @JsonProperty("adddate")
  public OffsetDateTime getAdddate() {
    return adddate;
  }

  public void setAdddate(OffsetDateTime adddate) {
    this.adddate = adddate;
  }

  public SolicitudArmadoCDCreate whseid(String whseid) {
    this.whseid = whseid;
    return this;
  }

  /**
   * Identificador de bodega/CD, usado como referencia de ubicación de servicio
   * @return whseid
   */
  @NotNull 
  @JsonProperty("whseid")
  public String getWhseid() {
    return whseid;
  }

  public void setWhseid(String whseid) {
    this.whseid = whseid;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SolicitudArmadoCDCreate solicitudArmadoCDCreate = (SolicitudArmadoCDCreate) o;
    return Objects.equals(this.sku, solicitudArmadoCDCreate.sku) &&
        Objects.equals(this.extUdfStr4, solicitudArmadoCDCreate.extUdfStr4) &&
        Objects.equals(this.extUdfStr3, solicitudArmadoCDCreate.extUdfStr3) &&
        Objects.equals(this.skuDescripcion, solicitudArmadoCDCreate.skuDescripcion) &&
        Objects.equals(this.originalqty, solicitudArmadoCDCreate.originalqty) &&
        Objects.equals(this.externorderkey, solicitudArmadoCDCreate.externorderkey) &&
        Objects.equals(this.adddate, solicitudArmadoCDCreate.adddate) &&
        Objects.equals(this.whseid, solicitudArmadoCDCreate.whseid);
  }

  @Override
  public int hashCode() {
    return Objects.hash(sku, extUdfStr4, extUdfStr3, skuDescripcion, originalqty, externorderkey, adddate, whseid);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SolicitudArmadoCDCreate {\n");
    sb.append("    sku: ").append(toIndentedString(sku)).append("\n");
    sb.append("    extUdfStr4: ").append(toIndentedString(extUdfStr4)).append("\n");
    sb.append("    extUdfStr3: ").append(toIndentedString(extUdfStr3)).append("\n");
    sb.append("    skuDescripcion: ").append(toIndentedString(skuDescripcion)).append("\n");
    sb.append("    originalqty: ").append(toIndentedString(originalqty)).append("\n");
    sb.append("    externorderkey: ").append(toIndentedString(externorderkey)).append("\n");
    sb.append("    adddate: ").append(toIndentedString(adddate)).append("\n");
    sb.append("    whseid: ").append(toIndentedString(whseid)).append("\n");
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

