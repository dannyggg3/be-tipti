package com.digitalsystemfroup.tipti.model;

import java.time.OffsetDateTime;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;


public class CuentacorreoDTO {

    private Long idcuentacorreo;

    @NotNull
    @Size(max = 25)
    private String tiponotificacion;

    @NotNull
    @Size(max = 100)
    private String host;

    @NotNull
    private Boolean tls;

    @NotNull
    @Size(max = 6)
    private String puerto;

    @NotNull
    @Size(max = 30)
    private String mailer;

    @Size(max = 100)
    private String correoemisor;

    @Size(max = 50)
    private String aliascorreoemisor;

    @Size(max = 100)
    private String clavecorreoemisor;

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

    private Long timeout;

    private Long idempresasucursal;

    @NotNull
    private Long idempresa;

    public Long getIdcuentacorreo() {
        return idcuentacorreo;
    }

    public void setIdcuentacorreo(final Long idcuentacorreo) {
        this.idcuentacorreo = idcuentacorreo;
    }

    public String getTiponotificacion() {
        return tiponotificacion;
    }

    public void setTiponotificacion(final String tiponotificacion) {
        this.tiponotificacion = tiponotificacion;
    }

    public String getHost() {
        return host;
    }

    public void setHost(final String host) {
        this.host = host;
    }

    public Boolean getTls() {
        return tls;
    }

    public void setTls(final Boolean tls) {
        this.tls = tls;
    }

    public String getPuerto() {
        return puerto;
    }

    public void setPuerto(final String puerto) {
        this.puerto = puerto;
    }

    public String getMailer() {
        return mailer;
    }

    public void setMailer(final String mailer) {
        this.mailer = mailer;
    }

    public String getCorreoemisor() {
        return correoemisor;
    }

    public void setCorreoemisor(final String correoemisor) {
        this.correoemisor = correoemisor;
    }

    public String getAliascorreoemisor() {
        return aliascorreoemisor;
    }

    public void setAliascorreoemisor(final String aliascorreoemisor) {
        this.aliascorreoemisor = aliascorreoemisor;
    }

    public String getClavecorreoemisor() {
        return clavecorreoemisor;
    }

    public void setClavecorreoemisor(final String clavecorreoemisor) {
        this.clavecorreoemisor = clavecorreoemisor;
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

    public Long getTimeout() {
        return timeout;
    }

    public void setTimeout(final Long timeout) {
        this.timeout = timeout;
    }

    public Long getIdempresasucursal() {
        return idempresasucursal;
    }

    public void setIdempresasucursal(final Long idempresasucursal) {
        this.idempresasucursal = idempresasucursal;
    }

    public Long getIdempresa() {
        return idempresa;
    }

    public void setIdempresa(final Long idempresa) {
        this.idempresa = idempresa;
    }

}
