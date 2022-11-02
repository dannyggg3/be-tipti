package com.digitalsystemfroup.tipti.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import javax.validation.constraints.Digits;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;


public class OrdenDTO {

    private Long idorden;

    @NotNull
    private Integer tipoorden;

    @NotNull
    private Integer anio;

    @NotNull
    private String descripcion;

    @Size(max = 50)
    private String referenciaexterna;

    @NotNull
    private Long secuencia;

    @Size(max = 25)
    private String codigo;

    @Size(max = 25)
    private String numerocomprobante;

    private OffsetDateTime fechaemision;

    @Size(max = 250)
    private String observacion;

    @NotNull
    @Digits(integer = 12, fraction = 2)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @Schema(type = "string", example = "84.08")
    private BigDecimal subtotal;

    @NotNull
    @Digits(integer = 12, fraction = 2)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @Schema(type = "string", example = "67.08")
    private BigDecimal porcentajedescuento;

    @NotNull
    @Digits(integer = 12, fraction = 2)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @Schema(type = "string", example = "56.08")
    private BigDecimal descuento;

    @NotNull
    @Digits(integer = 12, fraction = 2)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @Schema(type = "string", example = "91.08")
    private BigDecimal porcentajeimpuesto;

    @NotNull
    @Digits(integer = 12, fraction = 2)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @Schema(type = "string", example = "50.08")
    private BigDecimal impuesto;

    @NotNull
    @Digits(integer = 12, fraction = 2)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @Schema(type = "string", example = "10.08")
    private BigDecimal subtotaltarifacero;

    @NotNull
    @Digits(integer = 12, fraction = 2)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @Schema(type = "string", example = "29.08")
    private BigDecimal subtotaltarifaiva;

    @NotNull
    @Digits(integer = 12, fraction = 2)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @Schema(type = "string", example = "28.08")
    private BigDecimal total;

    private OffsetDateTime fechavencimiento;

    private OffsetDateTime fechamaximadescuento;

    @NotNull
    @Size(max = 25)
    private String estadoorden;

    @NotNull
    @Size(max = 3)
    private String estado;

  
    private Long idempresasucursal;

  
    private OffsetDateTime fecharegistro;

   
    private OffsetDateTime fechamodificacion;

   
    private Long idusuariocrea;

  
    private Long idusuariomodifica;

   
    @Size(max = 20)
    private String iplog;


    private Long idclientefactura;

    @NotNull
    private Long idempresa;

    public Long getIdorden() {
        return idorden;
    }

    public void setIdorden(final Long idorden) {
        this.idorden = idorden;
    }

    public Integer getTipoorden() {
        return tipoorden;
    }

    public void setTipoorden(final Integer tipoorden) {
        this.tipoorden = tipoorden;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(final Integer anio) {
        this.anio = anio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(final String descripcion) {
        this.descripcion = descripcion;
    }

    public String getReferenciaexterna() {
        return referenciaexterna;
    }

    public void setReferenciaexterna(final String referenciaexterna) {
        this.referenciaexterna = referenciaexterna;
    }

    public Long getSecuencia() {
        return secuencia;
    }

    public void setSecuencia(final Long secuencia) {
        this.secuencia = secuencia;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(final String codigo) {
        this.codigo = codigo;
    }

    public String getNumerocomprobante() {
        return numerocomprobante;
    }

    public void setNumerocomprobante(final String numerocomprobante) {
        this.numerocomprobante = numerocomprobante;
    }

    public OffsetDateTime getFechaemision() {
        return fechaemision;
    }

    public void setFechaemision(final OffsetDateTime fechaemision) {
        this.fechaemision = fechaemision;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(final String observacion) {
        this.observacion = observacion;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(final BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public BigDecimal getPorcentajedescuento() {
        return porcentajedescuento;
    }

    public void setPorcentajedescuento(final BigDecimal porcentajedescuento) {
        this.porcentajedescuento = porcentajedescuento;
    }

    public BigDecimal getDescuento() {
        return descuento;
    }

    public void setDescuento(final BigDecimal descuento) {
        this.descuento = descuento;
    }

    public BigDecimal getPorcentajeimpuesto() {
        return porcentajeimpuesto;
    }

    public void setPorcentajeimpuesto(final BigDecimal porcentajeimpuesto) {
        this.porcentajeimpuesto = porcentajeimpuesto;
    }

    public BigDecimal getImpuesto() {
        return impuesto;
    }

    public void setImpuesto(final BigDecimal impuesto) {
        this.impuesto = impuesto;
    }

    public BigDecimal getSubtotaltarifacero() {
        return subtotaltarifacero;
    }

    public void setSubtotaltarifacero(final BigDecimal subtotaltarifacero) {
        this.subtotaltarifacero = subtotaltarifacero;
    }

    public BigDecimal getSubtotaltarifaiva() {
        return subtotaltarifaiva;
    }

    public void setSubtotaltarifaiva(final BigDecimal subtotaltarifaiva) {
        this.subtotaltarifaiva = subtotaltarifaiva;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(final BigDecimal total) {
        this.total = total;
    }

    public OffsetDateTime getFechavencimiento() {
        return fechavencimiento;
    }

    public void setFechavencimiento(final OffsetDateTime fechavencimiento) {
        this.fechavencimiento = fechavencimiento;
    }

    public OffsetDateTime getFechamaximadescuento() {
        return fechamaximadescuento;
    }

    public void setFechamaximadescuento(final OffsetDateTime fechamaximadescuento) {
        this.fechamaximadescuento = fechamaximadescuento;
    }

    public String getEstadoorden() {
        return estadoorden;
    }

    public void setEstadoorden(final String estadoorden) {
        this.estadoorden = estadoorden;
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

    public Long getIdclientefactura() {
        return idclientefactura;
    }

    public void setIdclientefactura(final Long idclientefactura) {
        this.idclientefactura = idclientefactura;
    }

    public Long getIdempresa() {
        return idempresa;
    }

    public void setIdempresa(final Long idempresa) {
        this.idempresa = idempresa;
    }

}
