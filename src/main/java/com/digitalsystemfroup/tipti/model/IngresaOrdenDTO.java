package com.digitalsystemfroup.tipti.model;

import java.util.List;

public class IngresaOrdenDTO {
	
	
	  private Long idempresasucursal;
	  private Long idUsuario;
	  private Long idBodega;
	  private Long idempresa;
	  private String iplog;
      private OrdenDTO orden;
      private List<DetalleordenDTO> detalle;
      
      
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
	public String getIplog() {
		return iplog;
	}
	public void setIplog(String iplog) {
		this.iplog = iplog;
	}
	public OrdenDTO getOrden() {
		return orden;
	}
	public void setOrden(OrdenDTO orden) {
		this.orden = orden;
	}
	public List<DetalleordenDTO> getDetalle() {
		return detalle;
	}
	public void setDetalle(List<DetalleordenDTO> detalle) {
		this.detalle = detalle;
	}
	
	

}
