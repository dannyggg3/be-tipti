package com.digitalsystemfroup.request;



import com.digitalsystemfroup.tipti.model.PersonaDTO;
import com.digitalsystemfroup.tipti.model.ProveedorDTO;

public class CreateProveedorREQUEST {
	
	private PersonaDTO persona;
	private ProveedorDTO proveedor;
	public PersonaDTO getPersona() {
		return persona;
	}
	public void setPersona(PersonaDTO persona) {
		this.persona = persona;
	}
	public ProveedorDTO getProveedor() {
		return proveedor;
	}
	public void setProveedor(ProveedorDTO proveedor) {
		this.proveedor = proveedor;
	}
	
	

}
