package com.digitalsystemfroup.tipti.domain;

import java.time.OffsetDateTime;
import java.util.Set;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;


@Entity
public class Tipocatalogo {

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
    private Long idtipocatalogo;

    @Column(nullable = false, length = 25)
    private String codigo;

    @Column(nullable = false, length = 150)
    private String nombre;

    @Column(nullable = false, columnDefinition = "text")
    private String descripcion;

    @Column(nullable = false)
    private Boolean seleccionable;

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

    @OneToMany(mappedBy = "idtipocatalogo")
    private Set<Caracteristicaitem> idtipocatalogoCaracteristicaitems;

    @OneToMany(mappedBy = "idtipocatalogo")
    private Set<Catalogo> idtipocatalogoCatalogos;

    public Long getIdtipocatalogo() {
        return idtipocatalogo;
    }

    public void setIdtipocatalogo(final Long idtipocatalogo) {
        this.idtipocatalogo = idtipocatalogo;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(final String codigo) {
        this.codigo = codigo;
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

    public Boolean getSeleccionable() {
        return seleccionable;
    }

    public void setSeleccionable(final Boolean seleccionable) {
        this.seleccionable = seleccionable;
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

    public Set<Caracteristicaitem> getIdtipocatalogoCaracteristicaitems() {
        return idtipocatalogoCaracteristicaitems;
    }

    public void setIdtipocatalogoCaracteristicaitems(
            final Set<Caracteristicaitem> idtipocatalogoCaracteristicaitems) {
        this.idtipocatalogoCaracteristicaitems = idtipocatalogoCaracteristicaitems;
    }

    public Set<Catalogo> getIdtipocatalogoCatalogos() {
        return idtipocatalogoCatalogos;
    }

    public void setIdtipocatalogoCatalogos(final Set<Catalogo> idtipocatalogoCatalogos) {
        this.idtipocatalogoCatalogos = idtipocatalogoCatalogos;
    }

}
