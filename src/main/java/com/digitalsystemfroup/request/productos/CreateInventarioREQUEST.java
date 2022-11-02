package com.digitalsystemfroup.request.productos;

import java.util.List;

import javax.validation.constraints.Size;
public class CreateInventarioREQUEST {
	
	List<InventarioREQUEST> productos;
	  private Long idempresasucursal;
	  private Long idUsuario;
	  private Long idBodega;
	  private Long idempresa;
	  
	  public String getIplog() {
		return iplog;
	}

	public void setIplog(String iplog) {
		this.iplog = iplog;
	}

	@Size(max = 20)
	  private String iplog;
	
	public Long getIdempresa() {
		return idempresa;
	}

	public void setIdempresa(Long idempresa) {
		this.idempresa = idempresa;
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

	

	
	public List<InventarioREQUEST> getProductos() {
		return productos;
	}

	public void setProductos(List<InventarioREQUEST> productos) {
		this.productos = productos;
	}
	
	

}
