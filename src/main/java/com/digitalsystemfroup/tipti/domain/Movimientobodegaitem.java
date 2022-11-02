package com.digitalsystemfroup.tipti.domain;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;


@Entity
public class Movimientobodegaitem {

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
    private Long idmovimientobodegaitem;

    @Column(nullable = false)
    private Long descripciontipomovimiento;

    @Column(nullable = false, columnDefinition = "text")
    private String descripcion;

    @Column(nullable = false)
    private Integer cantidad;

    @Column(nullable = false)
    private Integer saldo;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal preciounitario;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal preciocosto;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal precioinventario;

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
    @JoinColumn(name = "iddetalleorden")
    private Detalleorden iddetalleorden;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idsaldobodegaitem", nullable = false)
    private Saldobodegaitem idsaldobodegaitem;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idtipomovimiento", nullable = false)
    private Tipomovimiento idtipomovimiento;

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

    public Detalleorden getIddetalleorden() {
        return iddetalleorden;
    }

    public void setIddetalleorden(final Detalleorden iddetalleorden) {
        this.iddetalleorden = iddetalleorden;
    }

    public Saldobodegaitem getIdsaldobodegaitem() {
        return idsaldobodegaitem;
    }

    public void setIdsaldobodegaitem(final Saldobodegaitem idsaldobodegaitem) {
        this.idsaldobodegaitem = idsaldobodegaitem;
    }

    public Tipomovimiento getIdtipomovimiento() {
        return idtipomovimiento;
    }

    public void setIdtipomovimiento(final Tipomovimiento idtipomovimiento) {
        this.idtipomovimiento = idtipomovimiento;
    }

}
