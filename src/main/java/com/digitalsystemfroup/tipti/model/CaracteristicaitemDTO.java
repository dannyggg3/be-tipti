package com.digitalsystemfroup.tipti.model;

import java.time.OffsetDateTime;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;


public class CaracteristicaitemDTO {

    private Long idcaracteristicaitem;

    private Long idcatalogo;

    @NotNull
    private String valor;

    @NotNull
    @Size(max = 3)
    private String estado;

    @NotNull
    private Long idempresasucursal;

    @NotNull
    private OffsetDateTime fecharegistro;

    @NotNull
    private OffsetDateTime fechamodificacion;

    @NotNull
    private Long idusuariocrea;

    @NotNull
    private Long idusuariomodifica;

    @NotNull
    @Size(max = 20)
    private String iplog;

    @NotNull
    private Long iditem;

    @NotNull
    private Long idtipocatalogo;

    public Long getIdcaracteristicaitem() {
        return idcaracteristicaitem;
    }

    public void setIdcaracteristicaitem(final Long idcaracteristicaitem) {
        this.idcaracteristicaitem = idcaracteristicaitem;
    }

    public Long getIdcatalogo() {
        return idcatalogo;
    }

    public void setIdcatalogo(final Long idcatalogo) {
        this.idcatalogo = idcatalogo;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(final String valor) {
        this.valor = valor;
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

    public Long getIditem() {
        return iditem;
    }

    public void setIditem(final Long iditem) {
        this.iditem = iditem;
    }

    public Long getIdtipocatalogo() {
        return idtipocatalogo;
    }

    public void setIdtipocatalogo(final Long idtipocatalogo) {
        this.idtipocatalogo = idtipocatalogo;
    }

}
