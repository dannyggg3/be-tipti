package com.digitalsystemfroup.tipti.model;

import java.util.List;

public class DesactivarItemDTO {
	
	 private Long idempresasucursal;
	 private Long idUsuario;
	 private Long idBodega;
	 private Long idempresa;
	 
	 List<ItemDesactivarDTO> items;

	public Long getIdempresasucursal() {
		return idempresasucursal;
	}

	public void setIdempresasucursal(Long idempresasucursal) {
		this.idempresasucursal = idempresasucursal;
	}

	public Long getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Long idUsuario) {
		this.idUsuario = idUsuario;
	}

	public Long getIdBodega() {
		return idBodega;
	}

	public void setIdBodega(Long idBodega) {
		this.idBodega = idBodega;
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
