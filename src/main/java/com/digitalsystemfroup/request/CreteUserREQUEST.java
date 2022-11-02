package com.digitalsystemfroup.request;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.digitalsystemfroup.tipti.model.PersonaDTO;

public class CreteUserREQUEST {
	
private PersonaDTO persona;
	
	@NotNull
    @Size(max = 100)
    private String usuario;

    @NotNull
    @Size(max = 100)
    private String clave;

	@NotNull
	private Long idempresa;
	
	@NotNull
	private Long idrol;
	
	@NotNull
	private Long idusuario;
	
	@NotNull
    @Size(max = 20)
    private String iplog;

	public String getIplog() {
		return iplog;
	}

	public void setIplog(String iplog) {
		this.iplog = iplog;
	}

	public PersonaDTO getPersona() {
		return persona;
	}

	public void setPersona(PersonaDTO persona) {
		this.persona = persona;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getClave() {
		return clave;
	}

	public void setClave(String clave) {
		this.clave = clave;
	}

	public Long getIdempresa() {
		return idempresa;
	}

	public void setIdempresa(Long idempresa) {
		this.idempresa = idempresa;
	}

	public Long getIdrol() {
		return idrol;
	}

	public void setIdrol(Long idrol) {
		this.idrol = idrol;
	}

	public Long getIdusuario() {
		return idusuario;
	}

	public void setIdusuario(Long idusuario) {
		this.idusuario = idusuario;
	}

}
