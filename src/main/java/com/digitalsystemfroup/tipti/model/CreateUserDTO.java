package com.digitalsystemfroup.tipti.model;




public class CreateUserDTO {
	
	private PersonaDTO persona;
	
	private UsuarioDTO usuario;
	
	private RolusuarioDTO rolusuario;

	public PersonaDTO getPersona() {
		return persona;
	}

	public void setPersona(PersonaDTO persona) {
		this.persona = persona;
	}

	public UsuarioDTO getUsuario() {
		return usuario;
	}

	public void setUsuario(UsuarioDTO usuario) {
		this.usuario = usuario;
	}

	public RolusuarioDTO getRolusuario() {
		return rolusuario;
	}

	public void setRolusuario(RolusuarioDTO rolusuario) {
		this.rolusuario = rolusuario;
	}


}
