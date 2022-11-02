package com.digitalsystemfroup.tipti.domain;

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
public class Transaccion {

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
    private Long idtransaccion;

    @Column(nullable = false, length = 150)
    private String nombre;

    @Column(nullable = false, length = 2000)
    private String descripcion;

    @Column(length = 100)
    private String pagina;

    @Column
    private Long orden;

    @Column
    private Long nivel;

    @Column(length = 50)
    private String icono;

    @Column(nullable = false, length = 100)
    private String estado;

    @Column(nullable = false)
    private Long idempresasucursal;

    @Column(nullable = false)
    private OffsetDateTime fechamodificacion;

    @Column(nullable = false)
    private OffsetDateTime fecharegistro;

    @Column(nullable = false)
    private Long idusuariocrea;

    @Column(nullable = false, length = 20)
    private String iplog;

    @Column(nullable = false)
    private Long idusuariomodifica;

    @OneToMany(mappedBy = "idtransaccion")
    private Set<Roltransaccion> idtransaccionRoltransaccions;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idmodulo", nullable = false)
    private Modulo idmodulo;

    @OneToMany(mappedBy = "idtransaccionPadre")
    private Set<Transaccion> idtransaccionPadreTransaccions;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idtransaccion_padre")
    private Transaccion idtransaccionPadre;

    public Long getIdtransaccion() {
        return idtransaccion;
    }

    public void setIdtransaccion(final Long idtransaccion) {
        this.idtransaccion = idtransaccion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(final String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(final String descripcion) {
        this.descripcion = descripcion;
    }

    public String getPagina() {
        return pagina;
    }

    public void setPagina(final String pagina) {
        this.pagina = pagina;
    }

    public Long getOrden() {
        return orden;
    }

    public void setOrden(final Long orden) {
        this.orden = orden;
    }

    public Long getNivel() {
        return nivel;
    }

    public void setNivel(final Long nivel) {
        this.nivel = nivel;
    }

    public String getIcono() {
        return icono;
    }

    public void setIcono(final String icono) {
        this.icono = icono;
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

    public OffsetDateTime getFechamodificacion() {
        return fechamodificacion;
    }

    public void setFechamodificacion(final OffsetDateTime fechamodificacion) {
        this.fechamodificacion = fechamodificacion;
    }

    public OffsetDateTime getFecharegistro() {
        return fecharegistro;
    }

    public void setFecharegistro(final OffsetDateTime fecharegistro) {
        this.fecharegistro = fecharegistro;
    }

    public Long getIdusuariocrea() {
        return idusuariocrea;
    }

    public void setIdusuariocrea(final Long idusuariocrea) {
        this.idusuariocrea = idusuariocrea;
    }

    public String getIplog() {
        return iplog;
    }

    public void setIplog(final String iplog) {
        this.iplog = iplog;
    }

    public Long getIdusuariomodifica() {
        return idusuariomodifica;
    }

    public void setIdusuariomodifica(final Long idusuariomodifica) {
        this.idusuariomodifica = idusuariomodifica;
    }

    public Set<Roltransaccion> getIdtransaccionRoltransaccions() {
        return idtransaccionRoltransaccions;
    }

    public void setIdtransaccionRoltransaccions(
            final Set<Roltransaccion> idtransaccionRoltransaccions) {
        this.idtransaccionRoltransaccions = idtransaccionRoltransaccions;
    }

    public Modulo getIdmodulo() {
        return idmodulo;
    }

    public void setIdmodulo(final Modulo idmodulo) {
        this.idmodulo = idmodulo;
    }

    public Set<Transaccion> getIdtransaccionPadreTransaccions() {
        return idtransaccionPadreTransaccions;
    }

    public void setIdtransaccionPadreTransaccions(
            final Set<Transaccion> idtransaccionPadreTransaccions) {
        this.idtransaccionPadreTransaccions = idtransaccionPadreTransaccions;
    }

    public Transaccion getIdtransaccionPadre() {
        return idtransaccionPadre;
    }

    public void setIdtransaccionPadre(final Transaccion idtransaccionPadre) {
        this.idtransaccionPadre = idtransaccionPadre;
    }

}
