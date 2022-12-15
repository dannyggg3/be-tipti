package com.digitalsystemfroup.tipti.model;

import java.util.List;

public class FiltrarProductosDTO {
	
	private List<ItemConsulta> itemConsulta;
	private int totalPages;
	private Long totalElemets;
	private int totalSize;
	public List<ItemConsulta> getItemConsulta() {
		return itemConsulta;
	}
	public void setItemConsulta(List<ItemConsulta> itemConsulta) {
		this.itemConsulta = itemConsulta;
	}
	public int getTotalPages() {
		return totalPages;
	}
	public void setTotalPages(int i) {
		this.totalPages = i;
	}
	public Long getTotalElemets() {
		return totalElemets;
	}
	public void setTotalElemets(Long totalElemets) {
		this.totalElemets = totalElemets;
	}
	public int getTotalSize() {
		return totalSize;
	}
	public void setTotalSize(int i) {
		this.totalSize = i;
	}
	
	
	

}
