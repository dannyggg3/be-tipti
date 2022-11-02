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
public class Usuario {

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
    private Long idusuario;

    @Column(nullable = false, length = 100)
    private String usuario;

    @Column(nullable = false, length = 100)
    private String clave;

    @Column(nullable = false, length = 100)
    private String descripcion;

    @Column
    private Integer tiempovigenciaclave;

    @Column
    private Boolean caducaclave;

    @Column
    private Boolean activado;

    @Column
    private OffsetDateTime fechaactivacion;

    @Column(length = 25)
    private String codigo;

    @Column(length = 100)
    private String email;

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

    @Column
    private Long idusuariomodifica;

    @Column(nullable = false, length = 20)
    private String iplog;

    @OneToMany(mappedBy = "idusuario")
    private Set<Bodegausuario> idusuarioBodegausuarios;

    @OneToMany(mappedBy = "idusuario")
    private Set<Claveusuariohistorial> idusuarioClaveusuariohistorials;

    @OneToMany(mappedBy = "idusuario")
    private Set<Rolusuario> idusuarioRolusuarios;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idempresa", nullable = false)
    private Empresa idempresa;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idpersona", nullable = false)
    private Persona idpersona;

    public Long getIdusuario() {
        return idusuario;
    }

    public void setIdusuario(final Long idusuario) {
        this.idusuario = idusuario;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(final String usuario) {
        this.usuario = usuario;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(final String clave) {
        this.clave = clave;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(final String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getTiempovigenciaclave() {
        return tiempovigenciaclave;
    }

    public void setTiempovigenciaclave(final Integer tiempovigenciaclave) {
        this.tiempovigenciaclave = tiempovigenciaclave;
    }

    public Boolean getCaducaclave() {
        return caducaclave;
    }

    public void setCaducaclave(final Boolean caducaclave) {
        this.caducaclave = caducaclave;
    }

    public Boolean getActivado() {
        return activado;
    }

    public void setActivado(final Boolean activado) {
        this.activado = activado;
    }

    public OffsetDateTime getFechaactivacion() {
        return fechaactivacion;
    }

    public void setFechaactivacion(final OffsetDateTime fechaactivacion) {
        this.fechaactivacion = fechaactivacion;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(final String codigo) {
        this.codigo = codigo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(final String email) {
        this.email = email;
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

    public Set<Bodegausuario> getIdusuarioBodegausuarios() {
        return idusuarioBodegausuarios;
    }

    public void setIdusuarioBodegausuarios(final Set<Bodegausuario> idusuarioBodegausuarios) {
        this.idusuarioBodegausuarios = idusuarioBodegausuarios;
    }

    public Set<Claveusuariohistorial> getIdusuarioClaveusuariohistorials() {
        return idusuarioClaveusuariohistorials;
    }

    public void setIdusuarioClaveusuariohistorials(
            final Set<Claveusuariohistorial> idusuarioClaveusuariohistorials) {
        this.idusuarioClaveusuariohistorials = idusuarioClaveusuariohistorials;
    }

    public Set<Rolusuario> getIdusuarioRolusuarios() {
        return idusuarioRolusuarios;
    }

    public void setIdusuarioRolusuarios(final Set<Rolusuario> idusuarioRolusuarios) {
        this.idusuarioRolusuarios = idusuarioRolusuarios;
    }

    public Empresa getIdempresa() {
        return idempresa;
    }

    public void setIdempresa(final Empresa idempresa) {
        this.idempresa = idempresa;
    }

    public Persona getIdpersona() {
        return idpersona;
    }

    public void setIdpersona(final Persona idpersona) {
        this.idpersona = idpersona;
    }

}
