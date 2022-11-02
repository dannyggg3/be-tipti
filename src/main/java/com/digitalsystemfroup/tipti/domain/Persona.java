package com.digitalsystemfroup.tipti.domain;

import java.time.LocalDate;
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
public class Persona {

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
    private Long idpersona;

    @Column(length = 200)
    private String nombre;

    @Column(length = 3)
    private String tipopersona;

    @Column(length = 200)
    private String nombrecomercial;

    @Column(length = 200)
    private String razonsocial;

    @Column(length = 3)
    private String tipoidentificacion;

    @Column(nullable = false, unique = true, length = 20)
    private String identificacion;

    @Column(length = 250)
    private String direccion;

    @Column
    private Long idprovincia;

    @Column(length = 50)
    private String telefono;

    @Column(length = 50)
    private String movil;

    @Column(length = 100)
    private String email;

    @Column
    private LocalDate fechanacimiento;

    @Column(length = 10)
    private String sexo;

    @Column(length = 10)
    private String genero;

    @Column(nullable = false)
    private Long idempresasucursal;

    @Column(nullable = false)
    private OffsetDateTime fechamodificacion;

    @Column(nullable = false)
    private OffsetDateTime fecharegistro;

    @Column(nullable = false)
    private Long idusuariocrea;

    @Column(nullable = false, length = 20)
    private String iplog;

    @Column(nullable = false)
    private Long idusuariomodifica;

    @Column(length = 3)
    private String estado;

    @Column(length = 100)
    private String apellidos;

    @Column(length = 100)
    private String nombres;

    @Column(length = 100)
    private String codigopostal;

    @Column(columnDefinition = "text")
    private String contactoemergencia;

    @Column(length = 150)
    private String ciudad;

    @Column
    private Long idciudad;

    @Column(length = 50)
    private String telefonoemergencia;

    @OneToMany(mappedBy = "idresponsable")
    private Set<Bodega> idresponsableBodegas;

    @OneToMany(mappedBy = "idclientefactura")
    private Set<Orden> idclientefacturaOrdens;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idpais")
    private Pais idpais;

    @OneToMany(mappedBy = "idpersona")
    private Set<Proveedor> idpersonaProveedors;

    @OneToMany(mappedBy = "idpersona")
    private Set<Usuario> idpersonaUsuarios;

    public Long getIdpersona() {
        return idpersona;
    }

    public void setIdpersona(final Long idpersona) {
        this.idpersona = idpersona;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(final String nombre) {
        this.nombre = nombre;
    }

    public String getTipopersona() {
        return tipopersona;
    }

    public void setTipopersona(final String tipopersona) {
        this.tipopersona = tipopersona;
    }

    public String getNombrecomercial() {
        return nombrecomercial;
    }

    public void setNombrecomercial(final String nombrecomercial) {
        this.nombrecomercial = nombrecomercial;
    }

    public String getRazonsocial() {
        return razonsocial;
    }

    public void setRazonsocial(final String razonsocial) {
        this.razonsocial = razonsocial;
    }

    public String getTipoidentificacion() {
        return tipoidentificacion;
    }

    public void setTipoidentificacion(final String tipoidentificacion) {
        this.tipoidentificacion = tipoidentificacion;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(final String identificacion) {
        this.identificacion = identificacion;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(final String direccion) {
        this.direccion = direccion;
    }

    public Long getIdprovincia() {
        return idprovincia;
    }

    public void setIdprovincia(final Long idprovincia) {
        this.idprovincia = idprovincia;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(final String telefono) {
        this.telefono = telefono;
    }

    public String getMovil() {
        return movil;
    }

    public void setMovil(final String movil) {
        this.movil = movil;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(final String email) {
        this.email = email;
    }

    public LocalDate getFechanacimiento() {
        return fechanacimiento;
    }

    public void setFechanacimiento(final LocalDate fechanacimiento) {
        this.fechanacimiento = fechanacimiento;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(final String sexo) {
        this.sexo = sexo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(final String genero) {
        this.genero = genero;
    }

    public Long getIdempresasucursal() {
        return idempresasucursal;
    }

    public void setIdempresasucursal(final Long idempresasucursal) {
        this.idempresasucursal = idempresasucursal;
    }

    public OffsetDateTime getFechamodificacion() {
        return fechamodificacion;
    }

    public void setFechamodificacion(final OffsetDateTime fechamodificacion) {
        this.fechamodificacion = fechamodificacion;
    }

    public OffsetDateTime getFecharegistro() {
        return fecharegistro;
    }

    public void setFecharegistro(final OffsetDateTime fecharegistro) {
        this.fecharegistro = fecharegistro;
    }

    public Long getIdusuariocrea() {
        return idusuariocrea;
    }

    public void setIdusuariocrea(final Long idusuariocrea) {
        this.idusuariocrea = idusuariocrea;
    }

    public String getIplog() {
        return iplog;
    }

    public void setIplog(final String iplog) {
        this.iplog = iplog;
    }

    public Long getIdusuariomodifica() {
        return idusuariomodifica;
    }

    public void setIdusuariomodifica(final Long idusuariomodifica) {
        this.idusuariomodifica = idusuariomodifica;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(final String estado) {
        this.estado = estado;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(final String apellidos) {
        this.apellidos = apellidos;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(final String nombres) {
        this.nombres = nombres;
    }

    public String getCodigopostal() {
        return codigopostal;
    }

    public void setCodigopostal(final String codigopostal) {
        this.codigopostal = codigopostal;
    }

    public String getContactoemergencia() {
        return contactoemergencia;
    }

    public void setContactoemergencia(final String contactoemergencia) {
        this.contactoemergencia = contactoemergencia;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(final String ciudad) {
        this.ciudad = ciudad;
    }

    public Long getIdciudad() {
        return idciudad;
    }

    public void setIdciudad(final Long idciudad) {
        this.idciudad = idciudad;
    }

    public String getTelefonoemergencia() {
        return telefonoemergencia;
    }

    public void setTelefonoemergencia(final String telefonoemergencia) {
        this.telefonoemergencia = telefonoemergencia;
    }

    public Set<Bodega> getIdresponsableBodegas() {
        return idresponsableBodegas;
    }

    public void setIdresponsableBodegas(final Set<Bodega> idresponsableBodegas) {
        this.idresponsableBodegas = idresponsableBodegas;
    }

    public Set<Orden> getIdclientefacturaOrdens() {
        return idclientefacturaOrdens;
    }

    public void setIdclientefacturaOrdens(final Set<Orden> idclientefacturaOrdens) {
        this.idclientefacturaOrdens = idclientefacturaOrdens;
    }

    public Pais getIdpais() {
        return idpais;
    }

    public void setIdpais(final Pais idpais) {
        this.idpais = idpais;
    }

    public Set<Proveedor> getIdpersonaProveedors() {
        return idpersonaProveedors;
    }

    public void setIdpersonaProveedors(final Set<Proveedor> idpersonaProveedors) {
        this.idpersonaProveedors = idpersonaProveedors;
    }

    public Set<Usuario> getIdpersonaUsuarios() {
        return idpersonaUsuarios;
    }

    public void setIdpersonaUsuarios(final Set<Usuario> idpersonaUsuarios) {
        this.idpersonaUsuarios = idpersonaUsuarios;
    }

}
