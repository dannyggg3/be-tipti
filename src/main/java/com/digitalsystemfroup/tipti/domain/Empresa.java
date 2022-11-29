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
public class Empresa {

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
    private Long idempresa;

    @Column(nullable = false, length = 15)
    private String ruc;

    @Column(nullable = false, length = 100)
    private String nombrecomercial;

    @Column(length = 100)
    private String razonsocial;

    @Column(length = 50)
    private String direccion;

    @Column(length = 15)
    private String telefono;

    @Column(length = 75)
    private String correoelectronico;

    @Column(length = 50)
    private String nombrecontacto;

    @Column(length = 50)
    private String telefonocontacto;

    @Column
    private String logo;

    @Column(length = 50)
    private String paginaweb;

    @Column(columnDefinition = "text")
    private String rutaalmacenamiento;

    @Column(nullable = false)
    private Boolean principal;

    @Column(nullable = false, length = 3)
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

    @Column(nullable = false)
    private Boolean aplicaivaferiado;

    @Column(nullable = false)
    private Long idpais;

    @OneToMany(mappedBy = "idempresa")
    private Set<Bodega> idempresaBodegas;

    @OneToMany(mappedBy = "idempresa")
    private Set<Cuentacorreo> idempresaCuentacorreos;

    @OneToMany(mappedBy = "idempresa")
    private Set<Empresasucursal> idempresaEmpresasucursals;

    @OneToMany(mappedBy = "idempresa")
    private Set<Orden> idempresaOrdens;

    @OneToMany(mappedBy = "idempresa")
    private Set<Parametro> idempresaParametros;

    @OneToMany(mappedBy = "idempresa")
    private Set<Producto> idempresaProductos;

    @OneToMany(mappedBy = "idempresa")
    private Set<Usuario> idempresaUsuarios;

    public Long getIdempresa() {
        return idempresa;
    }

    public void setIdempresa(final Long idempresa) {
        this.idempresa = idempresa;
    }

    public Long getIdpais() {
        return idpais;
    }

    public void setIdpais(final Long idpais) {
        this.idpais = idpais;
    }

    public String getRuc() {
        return ruc;
    }

    public void setRuc(final String ruc) {
        this.ruc = ruc;
    }

    public String getNombrecomercial() {
        return nombrecomercial;
    }

    public void setNombrecomercial(final String nombrecomercial) {
        this.nombrecomercial = nombrecomercial;
    }

    public String getRazonsocial() {
        return razonsocial;
    }

    public void setRazonsocial(final String razonsocial) {
        this.razonsocial = razonsocial;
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

    public String getCorreoelectronico() {
        return correoelectronico;
    }

    public void setCorreoelectronico(final String correoelectronico) {
        this.correoelectronico = correoelectronico;
    }

    public String getNombrecontacto() {
        return nombrecontacto;
    }

    public void setNombrecontacto(final String nombrecontacto) {
        this.nombrecontacto = nombrecontacto;
    }

    public String getTelefonocontacto() {
        return telefonocontacto;
    }

    public void setTelefonocontacto(final String telefonocontacto) {
        this.telefonocontacto = telefonocontacto;
    }

    public String getLogo() {
        return logo;
    }

    public void setLogo(final String logo) {
        this.logo = logo;
    }

    public String getPaginaweb() {
        return paginaweb;
    }

    public void setPaginaweb(final String paginaweb) {
        this.paginaweb = paginaweb;
    }

    public String getRutaalmacenamiento() {
        return rutaalmacenamiento;
    }

    public void setRutaalmacenamiento(final String rutaalmacenamiento) {
        this.rutaalmacenamiento = rutaalmacenamiento;
    }

    public Boolean getPrincipal() {
        return principal;
    }

    public void setPrincipal(final Boolean principal) {
        this.principal = principal;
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

    public Boolean getAplicaivaferiado() {
        return aplicaivaferiado;
    }

    public void setAplicaivaferiado(final Boolean aplicaivaferiado) {
        this.aplicaivaferiado = aplicaivaferiado;
    }

    public Set<Bodega> getIdempresaBodegas() {
        return idempresaBodegas;
    }

    public void setIdempresaBodegas(final Set<Bodega> idempresaBodegas) {
        this.idempresaBodegas = idempresaBodegas;
    }

    public Set<Cuentacorreo> getIdempresaCuentacorreos() {
        return idempresaCuentacorreos;
    }

    public void setIdempresaCuentacorreos(final Set<Cuentacorreo> idempresaCuentacorreos) {
        this.idempresaCuentacorreos = idempresaCuentacorreos;
    }

    public Set<Empresasucursal> getIdempresaEmpresasucursals() {
        return idempresaEmpresasucursals;
    }

    public void setIdempresaEmpresasucursals(final Set<Empresasucursal> idempresaEmpresasucursals) {
        this.idempresaEmpresasucursals = idempresaEmpresasucursals;
    }

    public Set<Orden> getIdempresaOrdens() {
        return idempresaOrdens;
    }

    public void setIdempresaOrdens(final Set<Orden> idempresaOrdens) {
        this.idempresaOrdens = idempresaOrdens;
    }

    public Set<Parametro> getIdempresaParametros() {
        return idempresaParametros;
    }

    public void setIdempresaParametros(final Set<Parametro> idempresaParametros) {
        this.idempresaParametros = idempresaParametros;
    }

    public Set<Producto> getIdempresaProductos() {
        return idempresaProductos;
    }

    public void setIdempresaProductos(final Set<Producto> idempresaProductos) {
        this.idempresaProductos = idempresaProductos;
    }

    public Set<Usuario> getIdempresaUsuarios() {
        return idempresaUsuarios;
    }

    public void setIdempresaUsuarios(final Set<Usuario> idempresaUsuarios) {
        this.idempresaUsuarios = idempresaUsuarios;
    }

}
