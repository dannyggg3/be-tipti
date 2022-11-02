package com.digitalsystemfroup.tipti.domain;

import java.time.OffsetDateTime;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;


@Entity
public class Cuentacorreo {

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
    private Long idcuentacorreo;

    @Column(nullable = false, length = 25)
    private String tiponotificacion;

    @Column(nullable = false, length = 100)
    private String host;

    @Column(nullable = false)
    private Boolean tls;

    @Column(nullable = false, length = 6)
    private String puerto;

    @Column(nullable = false, length = 30)
    private String mailer;

    @Column(length = 100)
    private String correoemisor;

    @Column(length = 50)
    private String aliascorreoemisor;

    @Column(length = 100)
    private String clavecorreoemisor;

    @Column(length = 3)
    private String estado;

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

    @Column
    private Long timeout;

    @Column
    private Long idempresasucursal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idempresa", nullable = false)
    private Empresa idempresa;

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

    public Empresa getIdempresa() {
        return idempresa;
    }

    public void setIdempresa(final Empresa idempresa) {
        this.idempresa = idempresa;
    }

}
