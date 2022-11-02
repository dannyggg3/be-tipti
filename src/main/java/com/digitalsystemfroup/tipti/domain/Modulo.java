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
public class Modulo {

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
    private Long idmodulo;

    @Column(nullable = false, length = 150)
    private String nombre;

    @Column(length = 150)
    private String descripcion;

    @Column(nullable = false, length = 100)
    private String directorio;

    @Column(nullable = false, length = 4)
    private String alias;

    @Column(length = 3)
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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idsistema", nullable = false)
    private Sistema idsistema;

    @OneToMany(mappedBy = "idmodulo")
    private Set<Transaccion> idmoduloTransaccions;

    public Long getIdmodulo() {
        return idmodulo;
    }

    public void setIdmodulo(final Long idmodulo) {
        this.idmodulo = idmodulo;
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

    public String getDirectorio() {
        return directorio;
    }

    public void setDirectorio(final String directorio) {
        this.directorio = directorio;
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(final String alias) {
        this.alias = alias;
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

    public Sistema getIdsistema() {
        return idsistema;
    }

    public void setIdsistema(final Sistema idsistema) {
        this.idsistema = idsistema;
    }

    public Set<Transaccion> getIdmoduloTransaccions() {
        return idmoduloTransaccions;
    }

    public void setIdmoduloTransaccions(final Set<Transaccion> idmoduloTransaccions) {
        this.idmoduloTransaccions = idmoduloTransaccions;
    }

}
