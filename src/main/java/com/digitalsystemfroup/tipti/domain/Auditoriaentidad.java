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
public class Auditoriaentidad {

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
    private Long idauditoriaentidad;

    @Column(nullable = false)
    private Long idregistro;

    @Column(nullable = false, length = 50)
    private String entidad;

    @Column(nullable = false, length = 50)
    private String clase;

    @Column(nullable = false, length = 30)
    private String esquema;

    @Column(nullable = false, length = 30)
    private String razon;

    @Column(nullable = false)
    private Long idempresasucursal;

    @Column(nullable = false)
    private OffsetDateTime fecharegistro;

    @Column(nullable = false)
    private Long idusuariolog;

    @Column(nullable = false, length = 20)
    private String iplog;

    @OneToMany(mappedBy = "idauditoriaentidad")
    private Set<Auditoriacampoentidad> idauditoriaentidadAuditoriacampoentidads;

    public Long getIdauditoriaentidad() {
        return idauditoriaentidad;
    }

    public void setIdauditoriaentidad(final Long idauditoriaentidad) {
        this.idauditoriaentidad = idauditoriaentidad;
    }

    public Long getIdregistro() {
        return idregistro;
    }

    public void setIdregistro(final Long idregistro) {
        this.idregistro = idregistro;
    }

    public String getEntidad() {
        return entidad;
    }

    public void setEntidad(final String entidad) {
        this.entidad = entidad;
    }

    public String getClase() {
        return clase;
    }

    public void setClase(final String clase) {
        this.clase = clase;
    }

    public String getEsquema() {
        return esquema;
    }

    public void setEsquema(final String esquema) {
        this.esquema = esquema;
    }

    public String getRazon() {
        return razon;
    }

    public void setRazon(final String razon) {
        this.razon = razon;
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

    public Set<Auditoriacampoentidad> getIdauditoriaentidadAuditoriacampoentidads() {
        return idauditoriaentidadAuditoriacampoentidads;
    }

    public void setIdauditoriaentidadAuditoriacampoentidads(
            final Set<Auditoriacampoentidad> idauditoriaentidadAuditoriacampoentidads) {
        this.idauditoriaentidadAuditoriacampoentidads = idauditoriaentidadAuditoriacampoentidads;
    }

}
