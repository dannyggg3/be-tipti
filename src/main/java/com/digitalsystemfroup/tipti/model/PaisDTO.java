package com.digitalsystemfroup.tipti.model;

import java.time.OffsetDateTime;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;


public class PaisDTO {

    private Long idpais;

    @Size(max = 20)
    private String codigoant;

    @NotNull
    @Size(max = 100)
    private String nombre;

    @NotNull
    @Size(max = 4)
    private String codigoint;

    @NotNull
    @Size(max = 20)
    private String alias;

    @NotNull
    private Long idempresasucursal;

    @NotNull
    private OffsetDateTime fechamodificacion;

    @NotNull
    private OffsetDateTime fecharegistro;

    @NotNull
    private Long idusuariolog;

    @NotNull
    @Size(max = 20)
    private String iplog;

    @Size(max = 100)
    private String nacionalidad;

    @Size(max = 100)
    private String capital;

    private Long nivel;

    public Long getIdpais() {
        return idpais;
    }

    public void setIdpais(final Long idpais) {
        this.idpais = idpais;
    }

    public String getCodigoant() {
        return codigoant;
    }

    public void setCodigoant(final String codigoant) {
        this.codigoant = codigoant;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(final String nombre) {
        this.nombre = nombre;
    }

    public String getCodigoint() {
        return codigoint;
    }

    public void setCodigoint(final String codigoint) {
        this.codigoint = codigoint;
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(final String alias) {
        this.alias = alias;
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

    public Long getIdusuariolog() {
        return idusuariolog;
    }

    public void setIdusuariolog(final Long idusuariolog) {
        this.idusuariolog = idusuariolog;
    }

    public String getIplog() {
        return iplog;
    }

    public void setIplog(final String iplog) {
        this.iplog = iplog;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(final String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    public String getCapital() {
        return capital;
    }

    public void setCapital(final String capital) {
        this.capital = capital;
    }

    public Long getNivel() {
        return nivel;
    }

    public void setNivel(final Long nivel) {
        this.nivel = nivel;
    }

}
