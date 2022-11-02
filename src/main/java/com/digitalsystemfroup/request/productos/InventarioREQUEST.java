package com.digitalsystemfroup.request.productos;

import com.digitalsystemfroup.tipti.model.DetalleprecioDTO;
import com.digitalsystemfroup.tipti.model.ItemDTO;
import com.digitalsystemfroup.tipti.model.ProductoDTO;
import com.digitalsystemfroup.tipti.model.SaldobodegaitemDTO;

public class InventarioREQUEST {
	
	
	private ProductoDTO producto;
	private ItemDTO item;
	private DetalleprecioDTO precio;
	private SaldobodegaitemDTO saldo;
	
	public ProductoDTO getProducto() {
		return producto;
	}
	public void setProducto(ProductoDTO producto) {
		this.producto = producto;
	}
	public ItemDTO getItem() {
		return item;
	}
	public void setItem(ItemDTO item) {
		this.item = item;
	}
	public DetalleprecioDTO getPrecio() {
		return precio;
	}
	public void setPrecio(DetalleprecioDTO precio) {
		this.precio = precio;
	}
	public SaldobodegaitemDTO getSaldo() {
		return saldo;
	}
	public void setSaldo(SaldobodegaitemDTO saldo) {
		this.saldo = saldo;
	}
	
	

}
