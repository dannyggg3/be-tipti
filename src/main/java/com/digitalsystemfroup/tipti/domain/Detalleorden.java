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
public class Detalleorden {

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
    private Long iddetalleorden;

    @Column(nullable = false, length = 250)
    private String descripcion;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal precio;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal descuento;

    @Column(nullable = false)
    private Integer cantidad;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal subtotal;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal porcentajeimpuesto;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal impuesto;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal total;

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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "iditem", nullable = false)
    private Item iditem;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idorden", nullable = false)
    private Orden idorden;

    @OneToMany(mappedBy = "iddetalleorden")
    private Set<Movimientobodegaitem> iddetalleordenMovimientobodegaitems;

    public Long getIddetalleorden() {
        return iddetalleorden;
    }

    public void setIddetalleorden(final Long iddetalleorden) {
        this.iddetalleorden = iddetalleorden;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(final String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(final BigDecimal precio) {
        this.precio = precio;
    }

    public BigDecimal getDescuento() {
        return descuento;
    }

    public void setDescuento(final BigDecimal descuento) {
        this.descuento = descuento;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(final Integer cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(final BigDecimal subtotal) {
        this.subtotal = subtotal;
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

    public Item getIditem() {
        return iditem;
    }

    public void setIditem(final Item iditem) {
        this.iditem = iditem;
    }

    public Orden getIdorden() {
        return idorden;
    }

    public void setIdorden(final Orden idorden) {
        this.idorden = idorden;
    }

    public Set<Movimientobodegaitem> getIddetalleordenMovimientobodegaitems() {
        return iddetalleordenMovimientobodegaitems;
    }

    public void setIddetalleordenMovimientobodegaitems(
            final Set<Movimientobodegaitem> iddetalleordenMovimientobodegaitems) {
        this.iddetalleordenMovimientobodegaitems = iddetalleordenMovimientobodegaitems;
    }

}
