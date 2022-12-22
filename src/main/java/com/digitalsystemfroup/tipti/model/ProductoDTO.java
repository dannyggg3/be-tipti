package com.digitalsystemfroup.tipti.model;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;


public class ProductoDTO {

    private Long idproducto;

    private Long idsubcategoria;

    @NotNull
    @Size(max = 25)
    private String codigo;

    @NotNull
    private String nombre;

    @NotNull
    private String descripcion;

    private Long secuencial;

    @NotNull
    private Boolean aplicaiva;

    @NotNull
    private Boolean aplicadescuento;

    @NotNull
    @Size(max = 3)
    private String estado;

    @NotNull
    private Long idempresasucursal;

 
    @Size(max = 255)
    private String fecharegistro;

 
    @Size(max = 255)
    private String fechamodificacion;


    private Long idusuariocrea;


    private Long idusuariomodifica;

 
    @Size(max = 20)
    private String iplog;

    @NotNull
    private Long idcategoria;


    private Long idempresa;

    @NotNull
    private Long idtipoproducto;

    private Long idiva;

    @NotNull
    private Long idunidadmedida;

    public Long getIdproducto() {
        return idproducto;
    }

    public void setIdproducto(final Long idproducto) {
        this.idproducto = idproducto;
    }

    public Long getIdsubcategoria() {
        return idsubcategoria;
    }

    public void setIdsubcategoria(final Long idsubcategoria) {
        this.idsubcategoria = idsubcategoria;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(final String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(final String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(final String descripcion) {
        this.descripcion = descripcion;
    }

    public Long getSecuencial() {
        return secuencial;
    }

    public void setSecuencial(final Long secuencial) {
        this.secuencial = secuencial;
    }

    public Boolean getAplicaiva() {
        return aplicaiva;
    }

    public void setAplicaiva(final Boolean aplicaiva) {
        this.aplicaiva = aplicaiva;
    }

    public Boolean getAplicadescuento() {
        return aplicadescuento;
    }

    public void setAplicadescuento(final Boolean aplicadescuento) {
        this.aplicadescuento = aplicadescuento;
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

    public String getFecharegistro() {
        return fecharegistro;
    }

    public void setFecharegistro(final String fecharegistro) {
        this.fecharegistro = fecharegistro;
    }

    public String getFechamodificacion() {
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

    public Long getIdcategoria() {
        return idcategoria;
    }

    public void setIdcategoria(final Long idcategoria) {
        this.idcategoria = idcategoria;
    }

    public Long getIdempresa() {
        return idempresa;
    }

    public void setIdempresa(final Long idempresa) {
        this.idempresa = idempresa;
    }

    public Long getIdtipoproducto() {
        return idtipoproducto;
    }

    public void setIdtipoproducto(final Long idtipoproducto) {
        this.idtipoproducto = idtipoproducto;
    }

    public Long getIdiva() {
		return idiva;
	}

	public void setIdiva(Long idiva) {
		this.idiva = idiva;
	}

	public Long getIdunidadmedida() {
        return idunidadmedida;
    }

    public void setIdunidadmedida(final Long idunidadmedida) {
        this.idunidadmedida = idunidadmedida;
    }

}