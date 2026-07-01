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
 * Payload para TARM — servicio en tienda, sin Beetrack
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-06-30T15:50:44.606542100-06:00[America/El_Salvador]", comments = "Generator version: 7.10.0")
public class SolicitudArmadoTiendaCreate {

  private String sku;

  private String extUdfStr4;

  private String extUdfStr3;

  private String skuDescripcion;

  private Integer originalqty;

  private String externorderkey;

  private String tiendaSolicitante;

  private String departamentoSolicitante;

  public SolicitudArmadoTiendaCreate() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public SolicitudArmadoTiendaCreate(String sku, String skuDescripcion, Integer originalqty, String externorderkey, String tiendaSolicitante, String departamentoSolicitante) {
    this.sku = sku;
    this.skuDescripcion = skuDescripcion;
    this.originalqty = originalqty;
    this.externorderkey = externorderkey;
    this.tiendaSolicitante = tiendaSolicitante;
    this.departamentoSolicitante = departamentoSolicitante;
  }

  public SolicitudArmadoTiendaCreate sku(String sku) {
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

  public SolicitudArmadoTiendaCreate extUdfStr4(String extUdfStr4) {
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

  public SolicitudArmadoTiendaCreate extUdfStr3(String extUdfStr3) {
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

  public SolicitudArmadoTiendaCreate skuDescripcion(String skuDescripcion) {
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

  public SolicitudArmadoTiendaCreate originalqty(Integer originalqty) {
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

  public SolicitudArmadoTiendaCreate externorderkey(String externorderkey) {
    this.externorderkey = externorderkey;
    return this;
  }

  /**
   * Para TARM: identificador del formulario / pedido tipo 63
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

  public SolicitudArmadoTiendaCreate tiendaSolicitante(String tiendaSolicitante) {
    this.tiendaSolicitante = tiendaSolicitante;
    return this;
  }

  /**
   * Código de tienda donde se ejecuta el servicio
   * @return tiendaSolicitante
   */
  @NotNull 
  @JsonProperty("tiendaSolicitante")
  public String getTiendaSolicitante() {
    return tiendaSolicitante;
  }

  public void setTiendaSolicitante(String tiendaSolicitante) {
    this.tiendaSolicitante = tiendaSolicitante;
  }

  public SolicitudArmadoTiendaCreate departamentoSolicitante(String departamentoSolicitante) {
    this.departamentoSolicitante = departamentoSolicitante;
    return this;
  }

  /**
   * Get departamentoSolicitante
   * @return departamentoSolicitante
   */
  @NotNull 
  @JsonProperty("departamentoSolicitante")
  public String getDepartamentoSolicitante() {
    return departamentoSolicitante;
  }

  public void setDepartamentoSolicitante(String departamentoSolicitante) {
    this.departamentoSolicitante = departamentoSolicitante;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SolicitudArmadoTiendaCreate solicitudArmadoTiendaCreate = (SolicitudArmadoTiendaCreate) o;
    return Objects.equals(this.sku, solicitudArmadoTiendaCreate.sku) &&
        Objects.equals(this.extUdfStr4, solicitudArmadoTiendaCreate.extUdfStr4) &&
        Objects.equals(this.extUdfStr3, solicitudArmadoTiendaCreate.extUdfStr3) &&
        Objects.equals(this.skuDescripcion, solicitudArmadoTiendaCreate.skuDescripcion) &&
        Objects.equals(this.originalqty, solicitudArmadoTiendaCreate.originalqty) &&
        Objects.equals(this.externorderkey, solicitudArmadoTiendaCreate.externorderkey) &&
        Objects.equals(this.tiendaSolicitante, solicitudArmadoTiendaCreate.tiendaSolicitante) &&
        Objects.equals(this.departamentoSolicitante, solicitudArmadoTiendaCreate.departamentoSolicitante);
  }

  @Override
  public int hashCode() {
    return Objects.hash(sku, extUdfStr4, extUdfStr3, skuDescripcion, originalqty, externorderkey, tiendaSolicitante, departamentoSolicitante);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SolicitudArmadoTiendaCreate {\n");
    sb.append("    sku: ").append(toIndentedString(sku)).append("\n");
    sb.append("    extUdfStr4: ").append(toIndentedString(extUdfStr4)).append("\n");
    sb.append("    extUdfStr3: ").append(toIndentedString(extUdfStr3)).append("\n");
    sb.append("    skuDescripcion: ").append(toIndentedString(skuDescripcion)).append("\n");
    sb.append("    originalqty: ").append(toIndentedString(originalqty)).append("\n");
    sb.append("    externorderkey: ").append(toIndentedString(externorderkey)).append("\n");
    sb.append("    tiendaSolicitante: ").append(toIndentedString(tiendaSolicitante)).append("\n");
    sb.append("    departamentoSolicitante: ").append(toIndentedString(departamentoSolicitante)).append("\n");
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

