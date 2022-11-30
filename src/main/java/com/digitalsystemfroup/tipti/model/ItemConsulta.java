package com.digitalsystemfroup.tipti.model;

public class ItemConsulta {
	
	private ItemDTO item;
	private SaldobodegaitemDTO saldo;
	private DetalleprecioDTO detalleprecio;
	
	public DetalleprecioDTO getDetalleprecio() {
		return detalleprecio;
	}
	public void setDetalleprecio(DetalleprecioDTO detalleprecio) {
		this.detalleprecio = detalleprecio;
	}
	public ItemDTO getItem() {
		return item;
	}
	public void setItem(ItemDTO item) {
		this.item = item;
	}
	public SaldobodegaitemDTO getSaldo() {
		return saldo;
	}
	public void setSaldo(SaldobodegaitemDTO saldo) {
		this.saldo = saldo;
	}
	

}
