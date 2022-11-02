package com.digitalsystemfroup.tipti.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import javax.validation.constraints.Digits;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;


public class MovimientobodegaitemDTO {

    private Long idmovimientobodegaitem;

    @NotNull
    private Long descripciontipomovimiento;

    @NotNull
    private String descripcion;

    @NotNull
    private Integer cantidad;

    @NotNull
    private Integer saldo;

    @NotNull
    @Digits(integer = 12, fraction = 2)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @Schema(type = "string", example = "45.08")
    private BigDecimal preciounitario;

    @NotNull
    @Digits(integer = 12, fraction = 2)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @Schema(type = "string", example = "64.08")
    private BigDecimal preciocosto;

    @NotNull
    @Digits(integer = 12, fraction = 2)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @Schema(type = "string", example = "11.08")
    private BigDecimal precioinventario;

    @NotNull
    @Digits(integer = 12, fraction = 2)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @Schema(type = "string", example = "28.08")
    private BigDecimal total;

    @NotNull
    @Size(max = 3)
    private String estado;

    @NotNull
    private Long idempresasucursal;

    @NotNull
    private OffsetDateTime fecharegistro;

    @NotNull
    private OffsetDateTime fechamodificacion;

    @NotNull
    private Long idusuariocrea;

    @NotNull
    private Long idusuariomodifica;

    @NotNull
    @Size(max = 20)
    private String iplog;

    private Long iddetalleorden;

    @NotNull
    private Long idsaldobodegaitem;

    @NotNull
    private Long idtipomovimiento;

    public Long getIdmovimientobodegaitem() {
        return idmovimientobodegaitem;
    }

    public void setIdmovimientobodegaitem(final Long idmovimientobodegaitem) {
        this.idmovimientobodegaitem = idmovimientobodegaitem;
    }

    public Long getDescripciontipomovimiento() {
        return descripciontipomovimiento;
    }

    public void setDescripciontipomovimiento(final Long descripciontipomovimiento) {
        this.descripciontipomovimiento = descripciontipomovimiento;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(final String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(final Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Integer getSaldo() {
        return saldo;
    }

    public void setSaldo(final Integer saldo) {
        this.saldo = saldo;
    }

    public BigDecimal getPreciounitario() {
        return preciounitario;
    }

    public void setPreciounitario(final BigDecimal preciounitario) {
        this.preciounitario = preciounitario;
    }

    public BigDecimal getPreciocosto() {
        return preciocosto;
    }

    public void setPreciocosto(final BigDecimal preciocosto) {
        this.preciocosto = preciocosto;
    }

    public BigDecimal getPrecioinventario() {
        return precioinventario;
    }

    public void setPrecioinventario(final BigDecimal precioinventario) {
        this.precioinventario = precioinventario;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(final BigDecimal total) {
        this.total = total;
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

    public OffsetDateTime getFecharegistro() {
        return fecharegistro;
    }

    public void setFecharegistro(final OffsetDateTime fecharegistro) {
        this.fecharegistro = fecharegistro;
    }

    public OffsetDateTime getFechamodificacion() {
        return fechamodificacion;
    }

    public void setFechamodificacion(final OffsetDateTime fechamodificacion) {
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

    public Long getIddetalleorden() {
        return iddetalleorden;
    }

    public void setIddetalleorden(final Long iddetalleorden) {
        this.iddetalleorden = iddetalleorden;
    }

    public Long getIdsaldobodegaitem() {
        return idsaldobodegaitem;
    }

    public void setIdsaldobodegaitem(final Long idsaldobodegaitem) {
        this.idsaldobodegaitem = idsaldobodegaitem;
    }

    public Long getIdtipomovimiento() {
        return idtipomovimiento;
    }

    public void setIdtipomovimiento(final Long idtipomovimiento) {
        this.idtipomovimiento = idtipomovimiento;
    }

}
