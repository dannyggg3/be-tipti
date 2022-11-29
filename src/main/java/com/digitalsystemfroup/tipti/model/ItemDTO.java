package com.digitalsystemfroup.tipti.model;

import java.time.OffsetDateTime;

import javax.persistence.Column;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;


public class ItemDTO {

    private Long iditem;

    private Long idmodelo;

    @NotNull
    @Size(max = 25)
    private String codigointerno;

    @NotNull
    @Size(max = 25)
    private String codigoexterno;

    @NotNull
    private String nombre;

    @NotNull
    private String descripcion;

    private String caracteristica;

    @NotNull
    private Long medida;

    @NotNull
    private Long cantidadminimamayoreo;

    @NotNull
    private Boolean aplicapromocion;

    @NotNull
    @Size(max = 3)
    private String estado;

 
    private Long idempresasucursal;

   
    private String fecharegistro;

  
    private String fechamodificacion;

   
    private Long idusuariocrea;

   
    private Long idusuariomodifica;


    @Size(max = 20)
    private String iplog;

    @NotNull
    private Long idmarca;

   
    private Long idproducto;
    
	private String fabricante;
    
    @NotNull
    private Boolean stockdisponible;

    @NotNull
    private Boolean suscriptionittem;

    @NotNull
    private Boolean bulk;

    @NotNull
    private Boolean nomostrarenapp;

    private String novedad;


    private String urlimagen;

    private String urlimagen2;

    private String urlimagen3;

    public String getUrlimagen() {
		return urlimagen;
	}

	public void setUrlimagen(String urlimagen) {
		this.urlimagen = urlimagen;
	}

    public String getUrlimagen2() {
		return urlimagen2;
	}

	public void setUrlimagen2(String urlimagen2) {
		this.urlimagen2 = urlimagen2;
	}

    public String getUrlimagen3() {
		return urlimagen3;
	}

	public void setUrlimagen3(String urlimagen3) {
		this.urlimagen3 = urlimagen3;
	}
    
    
  
    public String getFabricante() {
		return fabricante;
	}

	public void setFabricante(String fabricante) {
		this.fabricante = fabricante;
	}

	public Boolean getStockdisponible() {
		return stockdisponible;
	}

	public void setStockdisponible(Boolean stockdisponible) {
		this.stockdisponible = stockdisponible;
	}

	public Boolean getSuscriptionittem() {
		return suscriptionittem;
	}

	public void setSuscriptionittem(Boolean suscriptionittem) {
		this.suscriptionittem = suscriptionittem;
	}

	public Boolean getBulk() {
		return bulk;
	}

	public void setBulk(Boolean bulk) {
		this.bulk = bulk;
	}

	public Boolean getNomostrarenapp() {
		return nomostrarenapp;
	}

	public void setNomostrarenapp(Boolean nomostrarenapp) {
		this.nomostrarenapp = nomostrarenapp;
	}

	public String getNovedad() {
		return novedad;
	}

	public void setNovedad(String novedad) {
		this.novedad = novedad;
	}

    

    public Long getIditem() {
        return iditem;
    }

    public void setIditem(final Long iditem) {
        this.iditem = iditem;
    }

    public Long getIdmodelo() {
        return idmodelo;
    }

    public void setIdmodelo(final Long idmodelo) {
        this.idmodelo = idmodelo;
    }

    public String getCodigointerno() {
        return codigointerno;
    }

    public void setCodigointerno(final String codigointerno) {
        this.codigointerno = codigointerno;
    }

    public String getCodigoexterno() {
        return codigoexterno;
    }

    public void setCodigoexterno(final String codigoexterno) {
        this.codigoexterno = codigoexterno;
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

    public String getCaracteristica() {
        return caracteristica;
    }

    public void setCaracteristica(final String caracteristica) {
        this.caracteristica = caracteristica;
    }

    public Long getMedida() {
        return medida;
    }

    public void setMedida(final Long medida) {
        this.medida = medida;
    }

    public Long getCantidadminimamayoreo() {
        return cantidadminimamayoreo;
    }

    public void setCantidadminimamayoreo(final Long cantidadminimamayoreo) {
        this.cantidadminimamayoreo = cantidadminimamayoreo;
    }

    public Boolean getAplicapromocion() {
        return aplicapromocion;
    }

    public void setAplicapromocion(final Boolean aplicapromocion) {
        this.aplicapromocion = aplicapromocion;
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

    public Long getIdmarca() {
        return idmarca;
    }

    public void setIdmarca(final Long idmarca) {
        this.idmarca = idmarca;
    }

    public Long getIdproducto() {
        return idproducto;
    }

    public void setIdproducto(final Long idproducto) {
        this.idproducto = idproducto;
    }

}
