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
public class Bodega {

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
    private Long idbodega;

    @Column
    private Long idbodegapadre;

    @Column(nullable = false)
    private Long idsucursal;

    @Column(nullable = false, length = 25)
    private String codigo;

    @Column(nullable = false, length = 200)
    private String nombre;

    @Column(columnDefinition = "text")
    private String descripcion;

    @Column
    private Boolean bodegaprincipal;

    @Column(columnDefinition = "text")
    private String direccion;

    @Column(length = 25)
    private String telefono;

    @Column(length = 50)
    private String ubicaciongeografica;

    @Column(nullable = false, length = 3)
    private String estado;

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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idempresa", nullable = false)
    private Empresa idempresa;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idempresasucursal", nullable = false)
    private Empresasucursal idempresasucursal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idresponsable", nullable = false)
    private Persona idresponsable;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idtipobodega", nullable = false)
    private Tipobodega idtipobodega;

    @OneToMany(mappedBy = "idbodega")
    private Set<Bodegausuario> idbodegaBodegausuarios;

    @OneToMany(mappedBy = "idbodega")
    private Set<Saldobodegaitem> idbodegaSaldobodegaitems;

    public Long getIdbodega() {
        return idbodega;
    }

    public void setIdbodega(final Long idbodega) {
        this.idbodega = idbodega;
    }

    public Long getIdbodegapadre() {
        return idbodegapadre;
    }

    public void setIdbodegapadre(final Long idbodegapadre) {
        this.idbodegapadre = idbodegapadre;
    }

    public Long getIdsucursal() {
        return idsucursal;
    }

    public void setIdsucursal(final Long idsucursal) {
        this.idsucursal = idsucursal;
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

    public Boolean getBodegaprincipal() {
        return bodegaprincipal;
    }

    public void setBodegaprincipal(final Boolean bodegaprincipal) {
        this.bodegaprincipal = bodegaprincipal;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(final String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(final String telefono) {
        this.telefono = telefono;
    }

    public String getUbicaciongeografica() {
        return ubicaciongeografica;
    }

    public void setUbicaciongeografica(final String ubicaciongeografica) {
        this.ubicaciongeografica = ubicaciongeografica;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(final String estado) {
        this.estado = estado;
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

    public Empresa getIdempresa() {
        return idempresa;
    }

    public void setIdempresa(final Empresa idempresa) {
        this.idempresa = idempresa;
    }

    public Empresasucursal getIdempresasucursal() {
        return idempresasucursal;
    }

    public void setIdempresasucursal(final Empresasucursal idempresasucursal) {
        this.idempresasucursal = idempresasucursal;
    }

    public Persona getIdresponsable() {
        return idresponsable;
    }

    public void setIdresponsable(final Persona idresponsable) {
        this.idresponsable = idresponsable;
    }

    public Tipobodega getIdtipobodega() {
        return idtipobodega;
    }

    public void setIdtipobodega(final Tipobodega idtipobodega) {
        this.idtipobodega = idtipobodega;
    }

    public Set<Bodegausuario> getIdbodegaBodegausuarios() {
        return idbodegaBodegausuarios;
    }

    public void setIdbodegaBodegausuarios(final Set<Bodegausuario> idbodegaBodegausuarios) {
        this.idbodegaBodegausuarios = idbodegaBodegausuarios;
    }

    public Set<Saldobodegaitem> getIdbodegaSaldobodegaitems() {
        return idbodegaSaldobodegaitems;
    }

    public void setIdbodegaSaldobodegaitems(final Set<Saldobodegaitem> idbodegaSaldobodegaitems) {
        this.idbodegaSaldobodegaitems = idbodegaSaldobodegaitems;
    }

}
