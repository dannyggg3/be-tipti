package com.digitalsystemfroup.tipti.model;

import java.time.OffsetDateTime;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;


public class BodegaDTO {

    private Long idbodega;

    private Long idbodegapadre;

    @NotNull
    private Long idsucursal;

    @NotNull
    @Size(max = 25)
    private String codigo;

    @NotNull
    @Size(max = 200)
    private String nombre;

    private String descripcion;

    private Boolean bodegaprincipal;

    private String direccion;

    @Size(max = 25)
    private String telefono;

    @Size(max = 50)
    private String ubicaciongeogafica;

    @NotNull
    @Size(max = 3)
    private String estado;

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

    @NotNull
    private Long idempresa;

    @NotNull
    private Long idempresasucursal;

    @NotNull
    private Long idresponsable;

    @NotNull
    private Long idtipobodega;

    public Long getIdbodega() {
        return idbodega;
    }

    public void setIdbodega(final Long idbodega) {
        this.idbodega = idbodega;
    }

    public Long getIdbodegapadre() {
        return idbodegapadre;
    }

    public void setIdbodegapadre(final Long idbodegapadre) {
        this.idbodegapadre = idbodegapadre;
    }

    public Long getIdsucursal() {
        return idsucursal;
    }

    public void setIdsucursal(final Long idsucursal) {
        this.idsucursal = idsucursal;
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

    public Boolean getBodegaprincipal() {
        return bodegaprincipal;
    }

    public void setBodegaprincipal(final Boolean bodegaprincipal) {
        this.bodegaprincipal = bodegaprincipal;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(final String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(final String telefono) {
        this.telefono = telefono;
    }

    public String getUbicaciongeogafica() {
        return ubicaciongeogafica;
    }

    public void setUbicaciongeogafica(final String ubicaciongeogafica) {
        this.ubicaciongeogafica = ubicaciongeogafica;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(final String estado) {
        this.estado = estado;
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

    public Long getIdempresa() {
        return idempresa;
    }

    public void setIdempresa(final Long idempresa) {
        this.idempresa = idempresa;
    }

    public Long getIdempresasucursal() {
        return idempresasucursal;
    }

    public void setIdempresasucursal(final Long idempresasucursal) {
        this.idempresasucursal = idempresasucursal;
    }

    public Long getIdresponsable() {
        return idresponsable;
    }

    public void setIdresponsable(final Long idresponsable) {
        this.idresponsable = idresponsable;
    }

    public Long getIdtipobodega() {
        return idtipobodega;
    }

    public void setIdtipobodega(final Long idtipobodega) {
        this.idtipobodega = idtipobodega;
    }

}
