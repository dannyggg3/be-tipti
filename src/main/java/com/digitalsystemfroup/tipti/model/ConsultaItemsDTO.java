package com.digitalsystemfroup.tipti.model;

import javax.validation.constraints.NotNull;

public class ConsultaItemsDTO {
	@NotNull
	private Long idCategoria;
	@NotNull
	private Long IdSubcategoria;
	@NotNull
	private String Texto;
	@NotNull
	private Long Empresa;
	
	public Long getIdCategoria() {
		return idCategoria;
	}
	public void setIdCategoria(Long idCategoria) {
		this.idCategoria = idCategoria;
	}
	public Long getIdSubcategoria() {
		return IdSubcategoria;
	}
	public void setIdSubcategoria(Long idSubcategoria) {
		IdSubcategoria = idSubcategoria;
	}
	public String getTexto() {
		return Texto;
	}
	public void setTexto(String texto) {
		Texto = texto;
	}
	public Long getEmpresa() {
		return Empresa;
	}
	public void setEmpresa(Long empresa) {
		Empresa = empresa;
	}
	
	
	
}
