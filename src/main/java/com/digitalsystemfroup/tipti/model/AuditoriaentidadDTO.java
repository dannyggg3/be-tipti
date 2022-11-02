package com.digitalsystemfroup.tipti.model;

import java.time.OffsetDateTime;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;


public class AuditoriaentidadDTO {

    private Long idauditoriaentidad;

    @NotNull
    private Long idregistro;

    @NotNull
    @Size(max = 50)
    private String entidad;

    @NotNull
    @Size(max = 50)
    private String clase;

    @NotNull
    @Size(max = 30)
    private String esquema;

    @NotNull
    @Size(max = 30)
    private String razon;

    @NotNull
    private Long idempresasucursal;

    @NotNull
    private OffsetDateTime fecharegistro;

    @NotNull
    private Long idusuariolog;

    @NotNull
    @Size(max = 20)
    private String iplog;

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

}
