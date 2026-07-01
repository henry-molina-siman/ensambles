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
 * Payload común a ASSE (origen WMS) y CARM (origen guía manual)
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-06-30T15:50:44.606542100-06:00[America/El_Salvador]", comments = "Generator version: 7.10.0")
public class SolicitudArmadoDomicilioCreate {

  private String bcompany;

  private String cphone1;

  private String cemail2;

  private Boolean extUdfStr8;

  private String caddress1;

  private String ccity;

  private String cstate;

  private Float extUdfStr1;

  private Float extUdfStr2;

  private String sku;

  private String extUdfStr4;

  private String extUdfStr3;

  private String skuDescripcion;

  private Integer originalqty;

  private String externorderkey;

  private String referencenum;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private OffsetDateTime adddate;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private OffsetDateTime deliverydate;

  public SolicitudArmadoDomicilioCreate() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public SolicitudArmadoDomicilioCreate(String bcompany, String cphone1, String cemail2, String caddress1, String ccity, String cstate, String sku, String skuDescripcion, Integer originalqty, String externorderkey, OffsetDateTime adddate, OffsetDateTime deliverydate) {
    this.bcompany = bcompany;
    this.cphone1 = cphone1;
    this.cemail2 = cemail2;
    this.caddress1 = caddress1;
    this.ccity = ccity;
    this.cstate = cstate;
    this.sku = sku;
    this.skuDescripcion = skuDescripcion;
    this.originalqty = originalqty;
    this.externorderkey = externorderkey;
    this.adddate = adddate;
    this.deliverydate = deliverydate;
  }

  public SolicitudArmadoDomicilioCreate bcompany(String bcompany) {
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

  public SolicitudArmadoDomicilioCreate cphone1(String cphone1) {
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

  public SolicitudArmadoDomicilioCreate cemail2(String cemail2) {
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

  public SolicitudArmadoDomicilioCreate extUdfStr8(Boolean extUdfStr8) {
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

  public SolicitudArmadoDomicilioCreate caddress1(String caddress1) {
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

  public SolicitudArmadoDomicilioCreate ccity(String ccity) {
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

  public SolicitudArmadoDomicilioCreate cstate(String cstate) {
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

  public SolicitudArmadoDomicilioCreate extUdfStr1(Float extUdfStr1) {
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

  public SolicitudArmadoDomicilioCreate extUdfStr2(Float extUdfStr2) {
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

  public SolicitudArmadoDomicilioCreate sku(String sku) {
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

  public SolicitudArmadoDomicilioCreate extUdfStr4(String extUdfStr4) {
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

  public SolicitudArmadoDomicilioCreate extUdfStr3(String extUdfStr3) {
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

  public SolicitudArmadoDomicilioCreate skuDescripcion(String skuDescripcion) {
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

  public SolicitudArmadoDomicilioCreate originalqty(Integer originalqty) {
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

  public SolicitudArmadoDomicilioCreate externorderkey(String externorderkey) {
    this.externorderkey = externorderkey;
    return this;
  }

  /**
   * ID de orden en sistema de origen (Siman)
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

  public SolicitudArmadoDomicilioCreate referencenum(String referencenum) {
    this.referencenum = referencenum;
    return this;
  }

  /**
   * Número de factura del cliente
   * @return referencenum
   */
  @Size(max = 32) 
  @JsonProperty("referencenum")
  public String getReferencenum() {
    return referencenum;
  }

  public void setReferencenum(String referencenum) {
    this.referencenum = referencenum;
  }

  public SolicitudArmadoDomicilioCreate adddate(OffsetDateTime adddate) {
    this.adddate = adddate;
    return this;
  }

  /**
   * Fecha de ingreso en el sistema de origen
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

  public SolicitudArmadoDomicilioCreate deliverydate(OffsetDateTime deliverydate) {
    this.deliverydate = deliverydate;
    return this;
  }

  /**
   * Fecha estimada de entrega
   * @return deliverydate
   */
  @NotNull @Valid 
  @JsonProperty("deliverydate")
  public OffsetDateTime getDeliverydate() {
    return deliverydate;
  }

  public void setDeliverydate(OffsetDateTime deliverydate) {
    this.deliverydate = deliverydate;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SolicitudArmadoDomicilioCreate solicitudArmadoDomicilioCreate = (SolicitudArmadoDomicilioCreate) o;
    return Objects.equals(this.bcompany, solicitudArmadoDomicilioCreate.bcompany) &&
        Objects.equals(this.cphone1, solicitudArmadoDomicilioCreate.cphone1) &&
        Objects.equals(this.cemail2, solicitudArmadoDomicilioCreate.cemail2) &&
        Objects.equals(this.extUdfStr8, solicitudArmadoDomicilioCreate.extUdfStr8) &&
        Objects.equals(this.caddress1, solicitudArmadoDomicilioCreate.caddress1) &&
        Objects.equals(this.ccity, solicitudArmadoDomicilioCreate.ccity) &&
        Objects.equals(this.cstate, solicitudArmadoDomicilioCreate.cstate) &&
        Objects.equals(this.extUdfStr1, solicitudArmadoDomicilioCreate.extUdfStr1) &&
        Objects.equals(this.extUdfStr2, solicitudArmadoDomicilioCreate.extUdfStr2) &&
        Objects.equals(this.sku, solicitudArmadoDomicilioCreate.sku) &&
        Objects.equals(this.extUdfStr4, solicitudArmadoDomicilioCreate.extUdfStr4) &&
        Objects.equals(this.extUdfStr3, solicitudArmadoDomicilioCreate.extUdfStr3) &&
        Objects.equals(this.skuDescripcion, solicitudArmadoDomicilioCreate.skuDescripcion) &&
        Objects.equals(this.originalqty, solicitudArmadoDomicilioCreate.originalqty) &&
        Objects.equals(this.externorderkey, solicitudArmadoDomicilioCreate.externorderkey) &&
        Objects.equals(this.referencenum, solicitudArmadoDomicilioCreate.referencenum) &&
        Objects.equals(this.adddate, solicitudArmadoDomicilioCreate.adddate) &&
        Objects.equals(this.deliverydate, solicitudArmadoDomicilioCreate.deliverydate);
  }

  @Override
  public int hashCode() {
    return Objects.hash(bcompany, cphone1, cemail2, extUdfStr8, caddress1, ccity, cstate, extUdfStr1, extUdfStr2, sku, extUdfStr4, extUdfStr3, skuDescripcion, originalqty, externorderkey, referencenum, adddate, deliverydate);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SolicitudArmadoDomicilioCreate {\n");
    sb.append("    bcompany: ").append(toIndentedString(bcompany)).append("\n");
    sb.append("    cphone1: ").append(toIndentedString(cphone1)).append("\n");
    sb.append("    cemail2: ").append(toIndentedString(cemail2)).append("\n");
    sb.append("    extUdfStr8: ").append(toIndentedString(extUdfStr8)).append("\n");
    sb.append("    caddress1: ").append(toIndentedString(caddress1)).append("\n");
    sb.append("    ccity: ").append(toIndentedString(ccity)).append("\n");
    sb.append("    cstate: ").append(toIndentedString(cstate)).append("\n");
    sb.append("    extUdfStr1: ").append(toIndentedString(extUdfStr1)).append("\n");
    sb.append("    extUdfStr2: ").append(toIndentedString(extUdfStr2)).append("\n");
    sb.append("    sku: ").append(toIndentedString(sku)).append("\n");
    sb.append("    extUdfStr4: ").append(toIndentedString(extUdfStr4)).append("\n");
    sb.append("    extUdfStr3: ").append(toIndentedString(extUdfStr3)).append("\n");
    sb.append("    skuDescripcion: ").append(toIndentedString(skuDescripcion)).append("\n");
    sb.append("    originalqty: ").append(toIndentedString(originalqty)).append("\n");
    sb.append("    externorderkey: ").append(toIndentedString(externorderkey)).append("\n");
    sb.append("    referencenum: ").append(toIndentedString(referencenum)).append("\n");
    sb.append("    adddate: ").append(toIndentedString(adddate)).append("\n");
    sb.append("    deliverydate: ").append(toIndentedString(deliverydate)).append("\n");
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

