package com.digitalsystemfroup.tipti.model;

import java.time.OffsetDateTime;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;


public class FotografiaitemDTO {

    private Long idfotografiaitem;

    
    private Long iddocumento;

    @NotNull
    private Boolean anexado;

    @NotNull
    @Size(max = 3)
    private String estado;

    @NotNull
    private Long idempresasucursal;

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
    private Long iditem;


    @NotNull
    private String urlimagen;

    public String getUrlimagen() {
		return urlimagen;
	}

	public void setUrlimagen(String urlimagen) {
		this.urlimagen = urlimagen;
	}


    public Long getIdfotografiaitem() {
        return idfotografiaitem;
    }

    public void setIdfotografiaitem(final Long idfotografiaitem) {
        this.idfotografiaitem = idfotografiaitem;
    }

    public Long getIddocumento() {
        return iddocumento;
    }

    public void setIddocumento(final Long iddocumento) {
        this.iddocumento = iddocumento;
    }

    public Boolean getAnexado() {
        return anexado;
    }

    public void setAnexado(final Boolean anexado) {
        this.anexado = anexado;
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

    public Long getIditem() {
        return iditem;
    }

    public void setIditem(final Long iditem) {
        this.iditem = iditem;
    }

}
