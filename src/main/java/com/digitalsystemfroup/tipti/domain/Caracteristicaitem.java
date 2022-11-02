package com.digitalsystemfroup.tipti.domain;

import java.time.OffsetDateTime;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;


@Entity
public class Caracteristicaitem {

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
    private Long idcaracteristicaitem;

    @Column
    private Long idcatalogo;

    @Column(nullable = false, columnDefinition = "text")
    private String valor;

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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "iditem", nullable = false)
    private Item iditem;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idtipocatalogo", nullable = false)
    private Tipocatalogo idtipocatalogo;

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

    public Item getIditem() {
        return iditem;
    }

    public void setIditem(final Item iditem) {
        this.iditem = iditem;
    }

    public Tipocatalogo getIdtipocatalogo() {
        return idtipocatalogo;
    }

    public void setIdtipocatalogo(final Tipocatalogo idtipocatalogo) {
        this.idtipocatalogo = idtipocatalogo;
    }

}
