package com.digitalsystemfroup.request.productos;

import com.digitalsystemfroup.tipti.model.ItemDTO;
import com.digitalsystemfroup.tipti.model.ProductoDTO;

public class ProductItemREQUEST {
	
	private ProductoDTO producto;
	private ItemDTO item;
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

}
