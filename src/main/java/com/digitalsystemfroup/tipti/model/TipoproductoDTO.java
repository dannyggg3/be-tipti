package com.digitalsystemfroup.tipti.model;

import java.time.OffsetDateTime;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;


public class TipoproductoDTO {

    private Long idtipoproducto;

    @NotNull
    @Size(max = 25)
    private String codigo;

    @NotNull
    @Size(max = 200)
    private String nombre;

    private String descripcion;

    @NotNull
    @Size(max = 3)
    private String estado;

    @NotNull
    private Long idempresasucursal;

    @NotNull
    private String fechamodificacion;

    @NotNull
    private String fecharegistro;

    @NotNull
    private Long idusuariocrea;

    @NotNull
    private Long idusuariomodifica;

    @NotNull
    @Size(max = 20)
    private String iplog;

    public Long getIdtipoproducto() {
        return idtipoproducto;
    }

    public void setIdtipoproducto(final Long idtipoproducto) {
        this.idtipoproducto = idtipoproducto;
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

    public String  getFechamodificacion() {
        return fechamodificacion;
    }

    public void setFechamodificacion(final String fechamodificacion) {
        this.fechamodificacion = fechamodificacion;
    }

    public String  getFecharegistro() {
        return fecharegistro;
    }

    public void setFecharegistro(final String fecharegistro) {
        this.fecharegistro = fecharegistro;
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

}
