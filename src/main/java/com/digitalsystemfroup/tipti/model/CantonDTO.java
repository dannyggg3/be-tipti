package com.digitalsystemfroup.tipti.model;

import java.time.OffsetDateTime;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;


public class CantonDTO {

    private Long idcanton;

    @Size(max = 20)
    private String codigo;

    @NotNull
    @Size(max = 100)
    private String nombre;

    @NotNull
    @Size(max = 20)
    private String codigozip;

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

    @NotNull
    private Long idprovincia;

    public Long getIdcanton() {
        return idcanton;
    }

    public void setIdcanton(final Long idcanton) {
        this.idcanton = idcanton;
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

    public String getCodigozip() {
        return codigozip;
    }

    public void setCodigozip(final String codigozip) {
        this.codigozip = codigozip;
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

    public Long getIdprovincia() {
        return idprovincia;
    }

    public void setIdprovincia(final Long idprovincia) {
        this.idprovincia = idprovincia;
    }

}
