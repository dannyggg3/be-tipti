package com.digitalsystemfroup.tipti.model;

import java.util.List;

public class ActualizarSaldoDTO {
		
	List<ItemsSaldos> saldos;
	
	 private Long idempresasucursal;
	 private Long idUsuario;
	 private Long idBodega;
	 private Long idempresa;
	 
	public List<ItemsSaldos> getSaldos() {
		return saldos;
	}
	public void setSaldos(List<ItemsSaldos> saldos) {
		this.saldos = saldos;
	}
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
	 
	 

}
