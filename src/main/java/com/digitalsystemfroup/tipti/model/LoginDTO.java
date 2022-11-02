package com.digitalsystemfroup.tipti.model;

import java.time.OffsetDateTime;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LoginDTO {

    private Long idusuario;

    @NotNull
    @Size(max = 100)
    private String usuario;

  
    @NotNull
    @Size(max = 100)
    private String descripcion;

    private Integer tiempovigenciaclave;

    private Boolean caducaclave;

    private Boolean activado;

    private OffsetDateTime fechaactivacion;

    @Size(max = 25)
    private String codigo;

    @Size(max = 100)
    private String email;

    @NotNull
    @Size(max = 3)
    private String estado;

    @NotNull
    private Long idempresasucursal;

    @NotNull
    private OffsetDateTime fecharegistro;

    @NotNull
    private OffsetDateTime fechamodificacion;

    @NotNull
    private Long idusuariocrea;

    private Long idusuariomodifica;

    @NotNull
    @Size(max = 20)
    private String iplog;

    @NotNull
    private Long idempresa;

    @NotNull
    private Long idpersona;
    
    
    @JsonProperty("authToken")
   	private String authToken;
    
    
    

    public LoginDTO() {
		
	}

	public LoginDTO(Long idusuario, @NotNull @Size(max = 100) String usuario,
			@NotNull @Size(max = 100) String descripcion, Integer tiempovigenciaclave, Boolean caducaclave,
			Boolean activado, OffsetDateTime fechaactivacion, @Size(max = 25) String codigo,
			@Size(max = 100) String email, @NotNull @Size(max = 3) String estado, @NotNull Long idempresasucursal,
			@NotNull OffsetDateTime fecharegistro, @NotNull OffsetDateTime fechamodificacion,
			@NotNull Long idusuariocrea, Long idusuariomodifica, @NotNull @Size(max = 20) String iplog,
			@NotNull Long idempresa, @NotNull Long idpersona, String authToken) {

		this.idusuario = idusuario;
		this.usuario = usuario;
		this.descripcion = descripcion;
		this.tiempovigenciaclave = tiempovigenciaclave;
		this.caducaclave = caducaclave;
		this.activado = activado;
		this.fechaactivacion = fechaactivacion;
		this.codigo = codigo;
		this.email = email;
		this.estado = estado;
		this.idempresasucursal = idempresasucursal;
		this.fecharegistro = fecharegistro;
		this.fechamodificacion = fechamodificacion;
		this.idusuariocrea = idusuariocrea;
		this.idusuariomodifica = idusuariomodifica;
		this.iplog = iplog;
		this.idempresa = idempresa;
		this.idpersona = idpersona;
		this.authToken = authToken;
	}

	public Long getIdusuario() {
        return idusuario;
    }

    public void setIdusuario(final Long idusuario) {
        this.idusuario = idusuario;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(final String usuario) {
        this.usuario = usuario;
    }
    
    
    public String getAuthToken() {
        return authToken;
    }

    public void setAuthToken(final String authToken) {
        this.authToken = authToken;
    }
    


    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(final String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getTiempovigenciaclave() {
        return tiempovigenciaclave;
    }

    public void setTiempovigenciaclave(final Integer tiempovigenciaclave) {
        this.tiempovigenciaclave = tiempovigenciaclave;
    }

    public Boolean getCaducaclave() {
        return caducaclave;
    }

    public void setCaducaclave(final Boolean caducaclave) {
        this.caducaclave = caducaclave;
    }

    public Boolean getActivado() {
        return activado;
    }

    public void setActivado(final Boolean activado) {
        this.activado = activado;
    }

    public OffsetDateTime getFechaactivacion() {
        return fechaactivacion;
    }

    public void setFechaactivacion(final OffsetDateTime fechaactivacion) {
        this.fechaactivacion = fechaactivacion;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(final String codigo) {
        this.codigo = codigo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(final String email) {
        this.email = email;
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

    public Long getIdempresa() {
        return idempresa;
    }

    public void setIdempresa(final Long idempresa) {
        this.idempresa = idempresa;
    }

    public Long getIdpersona() {
        return idpersona;
    }

    public void setIdpersona(final Long idpersona) {
        this.idpersona = idpersona;
    }

}
