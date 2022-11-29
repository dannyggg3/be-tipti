package com.digitalsystemfroup.tipti.model;

public class ItemDesactivarDTO {
	
	 private String codigo;
	 
	 private boolean disponoble;
	 
	 private String motivo;
	 
	 private boolean nomostrarenapp;

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public boolean isDisponoble() {
		return disponoble;
	}

	public void setDisponoble(boolean disponoble) {
		this.disponoble = disponoble;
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
