package com.digitalsystemfroup.tipti.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import javax.validation.constraints.Digits;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;


public class DetalleprecioDTO {

    private Long iddetalleprecio;

    @NotNull
    @Digits(integer = 12, fraction = 2)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @Schema(type = "string", example = "64.08")
    private BigDecimal preciocosto;

    @NotNull
    @Digits(integer = 12, fraction = 2)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @Schema(type = "string", example = "34.08")
    private BigDecimal precionoafiliado;

    @NotNull
    @Digits(integer = 12, fraction = 2)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @Schema(type = "string", example = "74.08")
    private BigDecimal precioafiliado;


    @NotNull
    @Digits(integer = 12, fraction = 2)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @Schema(type = "string", example = "74.08")
    private BigDecimal precionoafiliadofinal;

    @NotNull
    @Digits(integer = 12, fraction = 2)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @Schema(type = "string", example = "74.08")
    private BigDecimal precioafiliadofinal;

    @NotNull
    @Digits(integer = 12, fraction = 2)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @Schema(type = "string", example = "54.08")
    private BigDecimal preciopromocion;

    @NotNull
    private Long cantidadpormayor;

    private String comentario;

    @NotNull
    private String fechainicio;

    private String fechafin;

    @NotNull
    private Boolean aplicapromocion;

    private String fechainiciopromocion;

    private String fechafinpromocion;

    @NotNull
    @Size(max = 3)
    private String estado;


    private Long idempresasucursal;

    
    private String fecharegistro;

    private String fechamodificacion;

   
    private Long idusuariocrea;

   
    private Long idusuariomodifica;


    @Size(max = 20)
    private String iplog;

   
    private Long iditem;

    public Long getIddetalleprecio() {
        return iddetalleprecio;
    }

    public void setIddetalleprecio(final Long iddetalleprecio) {
        this.iddetalleprecio = iddetalleprecio;
    }

    public BigDecimal getPreciocosto() {
        return preciocosto;
    }

    public void setPreciocosto(final BigDecimal preciocosto) {
        this.preciocosto = preciocosto;
    }

    public BigDecimal getPrecionoafiliadofinal () {
        return precionoafiliadofinal ;
    }

    public void setPrecionoafiliadofinal (final BigDecimal precionoafiliadofinal ) {
        this.precionoafiliadofinal  = precionoafiliadofinal ;
    }


    public BigDecimal getPrecioafiliadofinal  () {
        return precioafiliadofinal  ;
    }

    public void setPrecioafiliadofinal  (final BigDecimal precioafiliadofinal  ) {
        this.precioafiliadofinal   = precioafiliadofinal  ;
    }

    public BigDecimal getPrecionoafiliado() {
        return precionoafiliado;
    }

    public void setPrecionoafiliado(final BigDecimal precionoafiliado) {
        this.precionoafiliado = precionoafiliado;
    }

    public BigDecimal getPrecioafiliado() {
        return precioafiliado;
    }

    public void setPrecioafiliado(final BigDecimal precioafiliado) {
        this.precioafiliado = precioafiliado;
    }

    public BigDecimal getPreciopromocion() {
        return preciopromocion;
    }

    public void setPreciopromocion(final BigDecimal preciopromocion) {
        this.preciopromocion = preciopromocion;
    }

    public Long getCantidadpormayor() {
        return cantidadpormayor;
    }

    public void setCantidadpormayor(final Long cantidadpormayor) {
        this.cantidadpormayor = cantidadpormayor;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(final String comentario) {
        this.comentario = comentario;
    }

    public String  getFechainicio() {
        return fechainicio;
    }

    public void setFechainicio(final String fechainicio) {
        this.fechainicio = fechainicio;
    }

    public String  getFechafin() {
        return fechafin;
    }

    public void setFechafin(final String fechafin) {
        this.fechafin = fechafin;
    }

    public Boolean getAplicapromocion() {
        return aplicapromocion;
    }

    public void setAplicapromocion(final Boolean aplicapromocion) {
        this.aplicapromocion = aplicapromocion;
    }

    public String  getFechainiciopromocion() {
        return fechainiciopromocion;
    }

    public void setFechainiciopromocion(final String fechainiciopromocion) {
        this.fechainiciopromocion = fechainiciopromocion;
    }

    public String  getFechafinpromocion() {
        return fechafinpromocion;
    }

    public void setFechafinpromocion(final String fechafinpromocion) {
        this.fechafinpromocion = fechafinpromocion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(final String estado) {
        this.estado = estado;
    }

    public Long getIdempresasucursal() {
        return idempresasucursal;
    }

    public void setIdempresasucursal(final Long idempresasucursal) {
        this.idempresasucursal = idempresasucursal;
    }

    public String  getFecharegistro() {
        return fecharegistro;
    }

    public void setFecharegistro(final String fecharegistro) {
        this.fecharegistro = fecharegistro;
    }

    public String  getFechamodificacion() {
        return fechamodificacion;
    }

    public void setFechamodificacion(final String fechamodificacion) {
        this.fechamodificacion = fechamodificacion;
    }

    public Long getIdusuariocrea() {
        return idusuariocrea;
    }

    public void setIdusuariocrea(final Long idusuariocrea) {
        this.idusuariocrea = idusuariocrea;
    }

    public Long getIdusuariomodifica() {
        return idusuariomodifica;
    }

    public void setIdusuariomodifica(final Long idusuariomodifica) {
        this.idusuariomodifica = idusuariomodifica;
    }

    public String getIplog() {
        return iplog;
    }

    public void setIplog(final String iplog) {
        this.iplog = iplog;
    }

    public Long getIditem() {
        return iditem;
    }

    public void setIditem(final Long iditem) {
        this.iditem = iditem;
    }

}
