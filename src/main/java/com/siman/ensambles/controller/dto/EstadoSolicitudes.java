package com.siman.ensambles.controller.dto;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.siman.ensambles.controller.dto.EstadoSolicitudesSubOrdenesInner;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * EstadoSolicitudes
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-06-30T15:50:44.606542100-06:00[America/El_Salvador]", comments = "Generator version: 7.10.0")
public class EstadoSolicitudes {

  private String externorderkey;

  @Valid
  private List<@Valid EstadoSolicitudesSubOrdenesInner> subOrdenes = new ArrayList<>();

  public EstadoSolicitudes externorderkey(String externorderkey) {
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

  public EstadoSolicitudes subOrdenes(List<@Valid EstadoSolicitudesSubOrdenesInner> subOrdenes) {
    this.subOrdenes = subOrdenes;
    return this;
  }

  public EstadoSolicitudes addSubOrdenesItem(EstadoSolicitudesSubOrdenesInner subOrdenesItem) {
    if (this.subOrdenes == null) {
      this.subOrdenes = new ArrayList<>();
    }
    this.subOrdenes.add(subOrdenesItem);
    return this;
  }

  /**
   * Get subOrdenes
   * @return subOrdenes
   */
  @Valid 
  @JsonProperty("subOrdenes")
  public List<@Valid EstadoSolicitudesSubOrdenesInner> getSubOrdenes() {
    return subOrdenes;
  }

  public void setSubOrdenes(List<@Valid EstadoSolicitudesSubOrdenesInner> subOrdenes) {
    this.subOrdenes = subOrdenes;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    EstadoSolicitudes estadoSolicitudes = (EstadoSolicitudes) o;
    return Objects.equals(this.externorderkey, estadoSolicitudes.externorderkey) &&
        Objects.equals(this.subOrdenes, estadoSolicitudes.subOrdenes);
  }

  @Override
  public int hashCode() {
    return Objects.hash(externorderkey, subOrdenes);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class EstadoSolicitudes {\n");
    sb.append("    externorderkey: ").append(toIndentedString(externorderkey)).append("\n");
    sb.append("    subOrdenes: ").append(toIndentedString(subOrdenes)).append("\n");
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

