package com.digitalsystemfroup.tipti.domain;

import java.time.OffsetDateTime;
import java.util.Set;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;


@Entity
public class Item {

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
    private Long iditem;

    @Column
    private Long idmodelo;

    @Column(nullable = false, length = 25)
    private String codigointerno;

    @Column(nullable = false, length = 25)
    private String codigoexterno;

    @Column(nullable = false, columnDefinition = "text")
    private String nombre;

    @Column(nullable = false, columnDefinition = "text")
    private String descripcion;

    @Column(columnDefinition = "text")
    private String caracteristica;

    @Column(nullable = false)
    private Long medida;

    @Column(nullable = false)
    private Long cantidadminimamayoreo;

    @Column(nullable = false)
    private Boolean aplicapromocion;

    @Column(nullable = false, length = 3)
    private String estado;

    @Column(nullable = false)
    private Long idempresasucursal;

    @Column(nullable = false)
    private OffsetDateTime fecharegistro;

    @Column(nullable = false)
    private OffsetDateTime fechamodificacion;

    @Column(nullable = false)
    private Long idusuariocrea;

    @Column(nullable = false)
    private Long idusuariomodifica;

    @Column(nullable = false, length = 20)
    private String iplog;


    @Column(columnDefinition = "text")
    private String fabricante;
    
    @Column(nullable = false)
    private Boolean stockdisponible;

    @Column(nullable = false)
    private Boolean suscriptionittem;

    @Column(nullable = false)
    private Boolean bulk;

    @Column(nullable = false)
    private Boolean nomostrarenapp;

    @Column(columnDefinition = "text")
    private String novedad;



    @OneToMany(mappedBy = "iditem")
    private Set<Caracteristicaitem> iditemCaracteristicaitems;

    @OneToMany(mappedBy = "iditem")
    private Set<Detalleorden> iditemDetalleordens;

    @OneToMany(mappedBy = "iditem")
    private Set<Detalleprecio> iditemDetalleprecios;

    @OneToMany(mappedBy = "iditem")
    private Set<Fotografiaitem> iditemFotografiaitems;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idmarca", nullable = false)
    private Marca idmarca;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idproducto", nullable = false)
    private Producto idproducto;

    @OneToMany(mappedBy = "iditem")
    private Set<Saldobodegaitem> iditemSaldobodegaitems;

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

    public Set<Caracteristicaitem> getIditemCaracteristicaitems() {
        return iditemCaracteristicaitems;
    }

    public void setIditemCaracteristicaitems(
            final Set<Caracteristicaitem> iditemCaracteristicaitems) {
        this.iditemCaracteristicaitems = iditemCaracteristicaitems;
    }

    public Set<Detalleorden> getIditemDetalleordens() {
        return iditemDetalleordens;
    }

    public void setIditemDetalleordens(final Set<Detalleorden> iditemDetalleordens) {
        this.iditemDetalleordens = iditemDetalleordens;
    }

    public Set<Detalleprecio> getIditemDetalleprecios() {
        return iditemDetalleprecios;
    }

    public void setIditemDetalleprecios(final Set<Detalleprecio> iditemDetalleprecios) {
        this.iditemDetalleprecios = iditemDetalleprecios;
    }

    public Set<Fotografiaitem> getIditemFotografiaitems() {
        return iditemFotografiaitems;
    }

    public void setIditemFotografiaitems(final Set<Fotografiaitem> iditemFotografiaitems) {
        this.iditemFotografiaitems = iditemFotografiaitems;
    }

    public Marca getIdmarca() {
        return idmarca;
    }

    public void setIdmarca(final Marca idmarca) {
        this.idmarca = idmarca;
    }

    public Producto getIdproducto() {
        return idproducto;
    }

    public void setIdproducto(final Producto idproducto) {
        this.idproducto = idproducto;
    }

    public Set<Saldobodegaitem> getIditemSaldobodegaitems() {
        return iditemSaldobodegaitems;
    }

    public void setIditemSaldobodegaitems(final Set<Saldobodegaitem> iditemSaldobodegaitems) {
        this.iditemSaldobodegaitems = iditemSaldobodegaitems;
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


}
