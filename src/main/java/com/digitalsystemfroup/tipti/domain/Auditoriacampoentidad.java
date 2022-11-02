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
public class Auditoriacampoentidad {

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
    private Long idauditoriacampoentidad;

    @Column(length = 50)
    private String nombrecampo;

    @Column(length = 50)
    private String tipodatocampo;

    @Column(nullable = false, columnDefinition = "text")
    private String valorcampo;

    @Column(nullable = false)
    private Long idempresasucursal;

    @Column(nullable = false)
    private OffsetDateTime fecharegistro;

    @Column(nullable = false)
    private Long idusuariolog;

    @Column(nullable = false, length = 20)
    private String iplog;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idauditoriaentidad")
    private Auditoriaentidad idauditoriaentidad;

    public Long getIdauditoriacampoentidad() {
        return idauditoriacampoentidad;
    }

    public void setIdauditoriacampoentidad(final Long idauditoriacampoentidad) {
        this.idauditoriacampoentidad = idauditoriacampoentidad;
    }

    public String getNombrecampo() {
        return nombrecampo;
    }

    public void setNombrecampo(final String nombrecampo) {
        this.nombrecampo = nombrecampo;
    }

    public String getTipodatocampo() {
        return tipodatocampo;
    }

    public void setTipodatocampo(final String tipodatocampo) {
        this.tipodatocampo = tipodatocampo;
    }

    public String getValorcampo() {
        return valorcampo;
    }

    public void setValorcampo(final String valorcampo) {
        this.valorcampo = valorcampo;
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

    public Auditoriaentidad getIdauditoriaentidad() {
        return idauditoriaentidad;
    }

    public void setIdauditoriaentidad(final Auditoriaentidad idauditoriaentidad) {
        this.idauditoriaentidad = idauditoriaentidad;
    }

}
