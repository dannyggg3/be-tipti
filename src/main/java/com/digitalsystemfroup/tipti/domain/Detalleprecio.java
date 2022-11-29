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
public class Detalleprecio {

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
    private Long iddetalleprecio;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal preciocosto;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal precionoafiliado;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal precioafiliado;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal precionoafiliadofinal;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal precioafiliadofinal;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal preciopromocion;

    @Column(nullable = false)
    private Long cantidadpormayor;

    @Column(columnDefinition = "text")
    private String comentario;

    @Column(nullable = false)
    private OffsetDateTime fechainicio;

    @Column
    private OffsetDateTime fechafin;

    @Column(nullable = false)
    private Boolean aplicapromocion;

    @Column
    private OffsetDateTime fechainiciopromocion;

    @Column
    private OffsetDateTime fechafinpromocion;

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

    public OffsetDateTime getFechainicio() {
        return fechainicio;
    }

    public void setFechainicio(final OffsetDateTime fechainicio) {
        this.fechainicio = fechainicio;
    }

    public OffsetDateTime getFechafin() {
        return fechafin;
    }

    public void setFechafin(final OffsetDateTime fechafin) {
        this.fechafin = fechafin;
    }

    public Boolean getAplicapromocion() {
        return aplicapromocion;
    }

    public void setAplicapromocion(final Boolean aplicapromocion) {
        this.aplicapromocion = aplicapromocion;
    }

    public OffsetDateTime getFechainiciopromocion() {
        return fechainiciopromocion;
    }

    public void setFechainiciopromocion(final OffsetDateTime fechainiciopromocion) {
        this.fechainiciopromocion = fechainiciopromocion;
    }

    public OffsetDateTime getFechafinpromocion() {
        return fechafinpromocion;
    }

    public void setFechafinpromocion(final OffsetDateTime fechafinpromocion) {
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

}
