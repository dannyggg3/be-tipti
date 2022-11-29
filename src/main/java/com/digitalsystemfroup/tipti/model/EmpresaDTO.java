package com.digitalsystemfroup.tipti.model;

import java.time.OffsetDateTime;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;


public class EmpresaDTO {

    private Long idempresa;

    @NotNull
    @Size(max = 15)
    private String ruc;

    @NotNull
    @Size(max = 100)
    private String nombrecomercial;

    @Size(max = 100)
    private String razonsocial;

    @Size(max = 50)
    private String direccion;

    @Size(max = 15)
    private String telefono;

    @Size(max = 75)
    private String correoelectronico;

    @Size(max = 50)
    private String nombrecontacto;

    @Size(max = 50)
    private String telefonocontacto;

    @Size(max = 255)
    private String logo;

    @Size(max = 50)
    private String paginaweb;

    private String rutaalmacenamiento;

    @NotNull
    private Boolean principal;

    @NotNull
    @Size(max = 3)
    private String estado;

    @NotNull
    private String fecharegistro;

    @NotNull
    private String fechamodificacion;

    @NotNull
    private Long idusuariocrea;

    @NotNull
    private Long idusuariomodifica;

    @NotNull
    @Size(max = 20)
    private String iplog;

    @NotNull
    private Boolean aplicaivaferiado;


    @NotNull
    private Long  idpais;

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

    public String  getFecharegistro() {
        return fecharegistro;
    }

    public void setFecharegistro(final String fecharegistro) {
        this.fecharegistro = fecharegistro;
    }

    public String  getFechamodificacion() {
        return fechamodificacion;
    }

    public void setFechamodificacion(final String fechamodificacion) {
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

}
