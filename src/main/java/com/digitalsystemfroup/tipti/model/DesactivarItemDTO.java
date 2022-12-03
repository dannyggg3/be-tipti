package com.digitalsystemfroup.tipti.model;

import java.util.List;

public class DesactivarItemDTO {
	
	 private Long idempresasucursal;
	 private Long idusuario;
	 private Long idbodega;
	 private Long idempresa;
	 
	 List<ItemDesactivarDTO> items;

	public Long getIdempresasucursal() {
		return idempresasucursal;
	}

	public void setIdempresasucursal(Long idempresasucursal) {
		this.idempresasucursal = idempresasucursal;
	}

	public Long getIdusuario() {
		return idusuario;
	}

	public void setIdusuario(Long idusuario) {
		this.idusuario = idusuario;
	}

	public Long getIdbodega() {
		return idbodega;
	}

	public void setIdbodega(Long idbodega) {
		this.idbodega = idbodega;
	}

	public Long getIdempresa() {
		return idempresa;
	}

	public void setIdempresa(Long idempresa) {
		this.idempresa = idempresa;
	}

	public List<ItemDesactivarDTO> getItems() {
		return items;
	}

	public void setItems(List<ItemDesactivarDTO> items) {
		this.items = items;
	}
	 
	 

}
