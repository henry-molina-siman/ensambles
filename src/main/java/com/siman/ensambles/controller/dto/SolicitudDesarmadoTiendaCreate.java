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
 * Payload para DARM — primer momento del flujo de 3 pasos
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-06-30T15:50:44.606542100-06:00[America/El_Salvador]", comments = "Generator version: 7.10.0")
public class SolicitudDesarmadoTiendaCreate {

  private String sku;

  private String extUdfStr4;

  private String extUdfStr3;

  private String skuDescripcion;

  private Integer originalqty;

  private String externorderkey;

  private String tiendaSolicitante;

  private String guiaRelacionada;

  public SolicitudDesarmadoTiendaCreate() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public SolicitudDesarmadoTiendaCreate(String sku, String skuDescripcion, Integer originalqty, String externorderkey, String tiendaSolicitante, String guiaRelacionada) {
    this.sku = sku;
    this.skuDescripcion = skuDescripcion;
    this.originalqty = originalqty;
    this.externorderkey = externorderkey;
    this.tiendaSolicitante = tiendaSolicitante;
    this.guiaRelacionada = guiaRelacionada;
  }

  public SolicitudDesarmadoTiendaCreate sku(String sku) {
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

  public SolicitudDesarmadoTiendaCreate extUdfStr4(String extUdfStr4) {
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

  public SolicitudDesarmadoTiendaCreate extUdfStr3(String extUdfStr3) {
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

  public SolicitudDesarmadoTiendaCreate skuDescripcion(String skuDescripcion) {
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

  public SolicitudDesarmadoTiendaCreate originalqty(Integer originalqty) {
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

  public SolicitudDesarmadoTiendaCreate externorderkey(String externorderkey) {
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

  public SolicitudDesarmadoTiendaCreate tiendaSolicitante(String tiendaSolicitante) {
    this.tiendaSolicitante = tiendaSolicitante;
    return this;
  }

  /**
   * Get tiendaSolicitante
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

  public SolicitudDesarmadoTiendaCreate guiaRelacionada(String guiaRelacionada) {
    this.guiaRelacionada = guiaRelacionada;
    return this;
  }

  /**
   * Vínculo a la futura guía de retiro/entrega (momento 2 del flujo). ⚠ Pendiente confirmar si este vínculo también debe enviarse al partner. 
   * @return guiaRelacionada
   */
  @NotNull 
  @JsonProperty("guiaRelacionada")
  public String getGuiaRelacionada() {
    return guiaRelacionada;
  }

  public void setGuiaRelacionada(String guiaRelacionada) {
    this.guiaRelacionada = guiaRelacionada;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SolicitudDesarmadoTiendaCreate solicitudDesarmadoTiendaCreate = (SolicitudDesarmadoTiendaCreate) o;
    return Objects.equals(this.sku, solicitudDesarmadoTiendaCreate.sku) &&
        Objects.equals(this.extUdfStr4, solicitudDesarmadoTiendaCreate.extUdfStr4) &&
        Objects.equals(this.extUdfStr3, solicitudDesarmadoTiendaCreate.extUdfStr3) &&
        Objects.equals(this.skuDescripcion, solicitudDesarmadoTiendaCreate.skuDescripcion) &&
        Objects.equals(this.originalqty, solicitudDesarmadoTiendaCreate.originalqty) &&
        Objects.equals(this.externorderkey, solicitudDesarmadoTiendaCreate.externorderkey) &&
        Objects.equals(this.tiendaSolicitante, solicitudDesarmadoTiendaCreate.tiendaSolicitante) &&
        Objects.equals(this.guiaRelacionada, solicitudDesarmadoTiendaCreate.guiaRelacionada);
  }

  @Override
  public int hashCode() {
    return Objects.hash(sku, extUdfStr4, extUdfStr3, skuDescripcion, originalqty, externorderkey, tiendaSolicitante, guiaRelacionada);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SolicitudDesarmadoTiendaCreate {\n");
    sb.append("    sku: ").append(toIndentedString(sku)).append("\n");
    sb.append("    extUdfStr4: ").append(toIndentedString(extUdfStr4)).append("\n");
    sb.append("    extUdfStr3: ").append(toIndentedString(extUdfStr3)).append("\n");
    sb.append("    skuDescripcion: ").append(toIndentedString(skuDescripcion)).append("\n");
    sb.append("    originalqty: ").append(toIndentedString(originalqty)).append("\n");
    sb.append("    externorderkey: ").append(toIndentedString(externorderkey)).append("\n");
    sb.append("    tiendaSolicitante: ").append(toIndentedString(tiendaSolicitante)).append("\n");
    sb.append("    guiaRelacionada: ").append(toIndentedString(guiaRelacionada)).append("\n");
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

