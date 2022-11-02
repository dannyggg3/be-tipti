package com.digitalsystemfroup.tipti.model;

import java.time.OffsetDateTime;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;


public class DocumentoDTO {

    private Long iddocumento;

    @NotNull
    private Long valorid;

    @NotNull
    @Size(max = 150)
    private String nombre;

    @NotNull
    private String ruta;

    @Size(max = 10)
    private String formato;

    private String contenido;

    @NotNull
    @Size(max = 3)
    private String estado;

    @NotNull
    private Long idempresasucursal;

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

    private String subcarpeta;

    public Long getIddocumento() {
        return iddocumento;
    }

    public void setIddocumento(final Long iddocumento) {
        this.iddocumento = iddocumento;
    }

    public Long getValorid() {
        return valorid;
    }

    public void setValorid(final Long valorid) {
        this.valorid = valorid;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(final String nombre) {
        this.nombre = nombre;
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(final String ruta) {
        this.ruta = ruta;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(final String formato) {
        this.formato = formato;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(final String contenido) {
        this.contenido = contenido;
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

    public String getSubcarpeta() {
        return subcarpeta;
    }

    public void setSubcarpeta(final String subcarpeta) {
        this.subcarpeta = subcarpeta;
    }

}
