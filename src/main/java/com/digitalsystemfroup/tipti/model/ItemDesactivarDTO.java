package com.digitalsystemfroup.tipti.model;

public class ItemDesactivarDTO {
	
	 private String codigo;
	 
	 private boolean disponible;
	 
	 private String motivo;
	 
	 private boolean nomostrarenapp;

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public boolean isDisponible() {
		return disponible;
	}

	public void setDisponible(boolean disponible) {
		this.disponible = disponible;
	}

	public String getMotivo() {
		return motivo;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}

	public boolean isNomostrarenapp() {
		return nomostrarenapp;
	}

	public void setNomostrarenapp(boolean nomostrarenapp) {
		this.nomostrarenapp = nomostrarenapp;
	}
	 
	 

}
