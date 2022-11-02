package com.digitalsystemfroup.tipti.model;

import java.time.OffsetDateTime;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;


public class AuditoriacampoentidadDTO {

    private Long idauditoriacampoentidad;

    @Size(max = 50)
    private String nombrecampo;

    @Size(max = 50)
    private String tipodatocampo;

    @NotNull
    private String valorcampo;

    @NotNull
    private Long idempresasucursal;

    @NotNull
    private OffsetDateTime fecharegistro;

    @NotNull
    private Long idusuariolog;

    @NotNull
    @Size(max = 20)
    private String iplog;

    private Long idauditoriaentidad;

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

    public Long getIdauditoriaentidad() {
        return idauditoriaentidad;
    }

    public void setIdauditoriaentidad(final Long idauditoriaentidad) {
        this.idauditoriaentidad = idauditoriaentidad;
    }

}
