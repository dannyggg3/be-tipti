package com.digitalsystemfroup.tipti.domain;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Set;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;


@Entity
public class Orden {

    @Id
    @Column(nullable = false, updatable = false)
    @SequenceGenerator(
            name = "primary_sequence",
            sequenceName = "primary_sequence",
            allocationSize = 1,
            initialValue = 10000
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "primary_sequence"
    )
    private Long idorden;

    @Column(nullable = false)
    private Integer tipoorden;

    @Column(nullable = false)
    private Integer anio;

    @Column(nullable = false, columnDefinition = "text")
    private String descripcion;

    @Column(length = 50)
    private String referenciaexterna;

    @Column(nullable = false)
    private Long secuencia;

    @Column(length = 25)
    private String codigo;

    @Column(length = 25)
    private String numerocomprobante;

    @Column
    private OffsetDateTime fechaemision;

    @Column(length = 250)
    private String observacion;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal subtotal;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal porcentajedescuento;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal descuento;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal porcentajeimpuesto;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal impuesto;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal subtotaltarifacero;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal subtotaltarifaiva;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal total;

    @Column
    private OffsetDateTime fechavencimiento;

    @Column
    private OffsetDateTime fechamaximadescuento;

    @Column(nullable = false, length = 25)
    private String estadoorden;

    @Column(nullable = false, length = 3)
    private String estado;

    @Column(nullable = false)
    private Long idempresasucursal;

    @Column(nullable = false)
    private OffsetDateTime fecharegistro;

    @Column(nullable = false)
    private OffsetDateTime fechamodificacion;

    @Column(nullable = false)
    private Long idusuariocrea;

    @Column(nullable = false)
    private Long idusuariomodifica;

    @Column(nullable = false, length = 20)
    private String iplog;

    @OneToMany(mappedBy = "idorden")
    private Set<Detalleorden> idordenDetalleordens;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idclientefactura", nullable = false)
    private Persona idclientefactura;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idempresa", nullable = false)
    private Empresa idempresa;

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

    public Set<Detalleorden> getIdordenDetalleordens() {
        return idordenDetalleordens;
    }

    public void setIdordenDetalleordens(final Set<Detalleorden> idordenDetalleordens) {
        this.idordenDetalleordens = idordenDetalleordens;
    }

    public Persona getIdclientefactura() {
        return idclientefactura;
    }

    public void setIdclientefactura(final Persona idclientefactura) {
        this.idclientefactura = idclientefactura;
    }

    public Empresa getIdempresa() {
        return idempresa;
    }

    public void setIdempresa(final Empresa idempresa) {
        this.idempresa = idempresa;
    }

}
