package com.digitalsystemfroup.tipti.model;

import java.time.OffsetDateTime;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;


public class ModuloDTO {

    private Long idmodulo;

    @NotNull
    @Size(max = 150)
    private String nombre;

    @Size(max = 150)
    private String descripcion;

    @NotNull
    @Size(max = 100)
    private String directorio;

    @NotNull
    @Size(max = 4)
    private String alias;

    @Size(max = 3)
    private String estado;

    @NotNull
    private Long idempresasucursal;

    @NotNull
    private OffsetDateTime fechamodificacion;

    @NotNull
    private OffsetDateTime fecharegistro;

    @NotNull
    private Long idusuariocrea;

    @NotNull
    @Size(max = 20)
    private String iplog;

    @NotNull
    private Long idusuariomodifica;

    @NotNull
    private Long idsistema;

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

    public Long getIdsistema() {
        return idsistema;
    }

    public void setIdsistema(final Long idsistema) {
        this.idsistema = idsistema;
    }

}
