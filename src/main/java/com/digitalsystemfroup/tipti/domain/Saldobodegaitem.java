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
public class Saldobodegaitem {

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
    private Long idsaldobodegaitem;

    @Column(nullable = false)
    private Integer saldo;

    @Column(nullable = false)
    private Integer saldominimo;

    @Column(columnDefinition = "text")
    private String mailalerta;

    @Column(length = 3)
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

    @OneToMany(mappedBy = "idsaldobodegaitem")
    private Set<Movimientobodegaitem> idsaldobodegaitemMovimientobodegaitems;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idbodega", nullable = false)
    private Bodega idbodega;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "iditem", nullable = false)
    private Item iditem;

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

    public Set<Movimientobodegaitem> getIdsaldobodegaitemMovimientobodegaitems() {
        return idsaldobodegaitemMovimientobodegaitems;
    }

    public void setIdsaldobodegaitemMovimientobodegaitems(
            final Set<Movimientobodegaitem> idsaldobodegaitemMovimientobodegaitems) {
        this.idsaldobodegaitemMovimientobodegaitems = idsaldobodegaitemMovimientobodegaitems;
    }

    public Bodega getIdbodega() {
        return idbodega;
    }

    public void setIdbodega(final Bodega idbodega) {
        this.idbodega = idbodega;
    }

    public Item getIditem() {
        return iditem;
    }

    public void setIditem(final Item iditem) {
        this.iditem = iditem;
    }

}
