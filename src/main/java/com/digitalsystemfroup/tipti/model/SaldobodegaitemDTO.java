package com.digitalsystemfroup.tipti.model;

import java.time.OffsetDateTime;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;


public class SaldobodegaitemDTO {

    private Long idsaldobodegaitem;

    @NotNull
    private Integer saldo;

    @NotNull
    private Integer saldominimo;

    private String mailalerta;

    @Size(max = 3)
    private String estado;

    
    private Long idempresasucursal;

    
    private OffsetDateTime fecharegistro;

    
    private OffsetDateTime fechamodificacion;

   
    private Long idusuariocrea;


    private Long idusuariomodifica;

 
    @Size(max = 20)
    private String iplog;

  
    private Long idbodega;

   
    private Long iditem;

    public Long getIdsaldobodegaitem() {
        return idsaldobodegaitem;
    }

    public void setIdsaldobodegaitem(final Long idsaldobodegaitem) {
        this.idsaldobodegaitem = idsaldobodegaitem;
    }

    public Integer getSaldo() {
        return saldo;
    }

    public void setSaldo(final Integer saldo) {
        this.saldo = saldo;
    }

    public Integer getSaldominimo() {
        return saldominimo;
    }

    public void setSaldominimo(final Integer saldominimo) {
        this.saldominimo = saldominimo;
    }

    public String getMailalerta() {
        return mailalerta;
    }

    public void setMailalerta(final String mailalerta) {
        this.mailalerta = mailalerta;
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

    public Long getIdbodega() {
        return idbodega;
    }

    public void setIdbodega(final Long idbodega) {
        this.idbodega = idbodega;
    }

    public Long getIditem() {
        return iditem;
    }

    public void setIditem(final Long iditem) {
        this.iditem = iditem;
    }

}
