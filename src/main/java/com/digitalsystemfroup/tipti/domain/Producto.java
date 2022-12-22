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
public class Producto {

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
    private Long idproducto;

    @Column
    private Long idsubcategoria;

    @Column
    private Long idiva;

    @Column(nullable = false, length = 25)
    private String codigo;

    @Column(nullable = false, columnDefinition = "text")
    private String nombre;

    @Column(nullable = false, columnDefinition = "text")
    private String descripcion;

    @Column
    private Long secuencial;

    @Column(nullable = false)
    private Boolean aplicaiva;

    @Column(nullable = false)
    private Boolean aplicadescuento;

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

    @OneToMany(mappedBy = "idproducto")
    private Set<Item> idproductoItems;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idcategoria", nullable = false)
    private Categoria idcategoria;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idempresa", nullable = false)
    private Empresa idempresa;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idtipoproducto", nullable = false)
    private Tipoproducto idtipoproducto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idunidadmedida", nullable = false)
    private Unidadmedida idunidadmedida;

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

    public Long getIdiva() {
		return idiva;
	}

	public void setIdiva(Long idiva) {
		this.idiva = idiva;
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

    public Set<Item> getIdproductoItems() {
        return idproductoItems;
    }

    public void setIdproductoItems(final Set<Item> idproductoItems) {
        this.idproductoItems = idproductoItems;
    }

    public Categoria getIdcategoria() {
        return idcategoria;
    }

    public void setIdcategoria(final Categoria idcategoria) {
        this.idcategoria = idcategoria;
    }

    public Empresa getIdempresa() {
        return idempresa;
    }

    public void setIdempresa(final Empresa idempresa) {
        this.idempresa = idempresa;
    }

    public Tipoproducto getIdtipoproducto() {
        return idtipoproducto;
    }

    public void setIdtipoproducto(final Tipoproducto idtipoproducto) {
        this.idtipoproducto = idtipoproducto;
    }

    public Unidadmedida getIdunidadmedida() {
        return idunidadmedida;
    }

    public void setIdunidadmedida(final Unidadmedida idunidadmedida) {
        this.idunidadmedida = idunidadmedida;
    }

}