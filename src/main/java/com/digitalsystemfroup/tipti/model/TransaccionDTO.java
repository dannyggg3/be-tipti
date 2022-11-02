package com.digitalsystemfroup.tipti.model;

import java.time.OffsetDateTime;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;


public class TransaccionDTO {

    private Long idtransaccion;

    @NotNull
    @Size(max = 150)
    private String nombre;

    @NotNull
    @Size(max = 2000)
    private String descripcion;

    @Size(max = 100)
    private String pagina;

    private Long orden;

    private Long nivel;

    @Size(max = 50)
    private String icono;

    @NotNull
    @Size(max = 100)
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
    private Long idmodulo;

    private Long idtransaccionPadre;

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

    public Long getIdmodulo() {
        return idmodulo;
    }

    public void setIdmodulo(final Long idmodulo) {
        this.idmodulo = idmodulo;
    }

    public Long getIdtransaccionPadre() {
        return idtransaccionPadre;
    }

    public void setIdtransaccionPadre(final Long idtransaccionPadre) {
        this.idtransaccionPadre = idtransaccionPadre;
    }

}
