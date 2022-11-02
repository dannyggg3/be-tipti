package com.digitalsystemfroup.tipti.model;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;


public class PersonaDTO {

    private Long idpersona;

    @Size(max = 200)
    private String nombre;

    @Size(max = 3)
    private String tipopersona;

    @Size(max = 200)
    private String nombrecomercial;

    @Size(max = 200)
    private String razonsocial;

    @Size(max = 3)
    private String tipoidentificacion;

    @NotNull
    @Size(max = 20)
    private String identificacion;

    @Size(max = 250)
    private String direccion;

    private Long idprovincia;

    @Size(max = 50)
    private String telefono;

    @Size(max = 50)
    private String movil;

    @Size(max = 100)
    private String email;

    private LocalDate fechanacimiento;

    @Size(max = 10)
    private String sexo;

    @Size(max = 10)
    private String genero;

    @NotNull
    private Long idempresasucursal;

   
    private OffsetDateTime fechamodificacion;

   
    private OffsetDateTime fecharegistro;

    @NotNull
    private Long idusuariocrea;

    @NotNull
    @Size(max = 20)
    private String iplog;

    @NotNull
    private Long idusuariomodifica;

    @Size(max = 3)
    private String estado;

    @Size(max = 100)
    private String apellidos;

    @Size(max = 100)
    private String nombres;

    @Size(max = 100)
    private String codigopostal;

    private String contactoemergencia;

    @Size(max = 150)
    private String ciudad;

    private Long idciudad;

    @Size(max = 50)
    private String telefonoemergencia;

    private Long idpais;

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

    public Long getIdpais() {
        return idpais;
    }

    public void setIdpais(final Long idpais) {
        this.idpais = idpais;
    }

}
