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
public class Pais {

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
    private Long idpais;

    @Column(length = 20)
    private String codigoant;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, length = 4)
    private String codigoint;

    @Column(nullable = false, length = 20)
    private String alias;

    @Column(nullable = false)
    private Long idempresasucursal;

    @Column(nullable = false)
    private OffsetDateTime fechamodificacion;

    @Column(nullable = false)
    private OffsetDateTime fecharegistro;

    @Column(nullable = false)
    private Long idusuariolog;

    @Column(nullable = false, length = 20)
    private String iplog;

    @Column(length = 100)
    private String nacionalidad;

    @Column(length = 100)
    private String capital;

    @Column
    private Long nivel;

    @OneToMany(mappedBy = "idpais")
    private Set<Persona> idpaisPersonas;

    @OneToMany(mappedBy = "idpais")
    private Set<Provincia> idpaisProvincias;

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

    public Set<Persona> getIdpaisPersonas() {
        return idpaisPersonas;
    }

    public void setIdpaisPersonas(final Set<Persona> idpaisPersonas) {
        this.idpaisPersonas = idpaisPersonas;
    }

    public Set<Provincia> getIdpaisProvincias() {
        return idpaisProvincias;
    }

    public void setIdpaisProvincias(final Set<Provincia> idpaisProvincias) {
        this.idpaisProvincias = idpaisProvincias;
    }

}
