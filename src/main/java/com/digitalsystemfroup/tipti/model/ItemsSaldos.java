package com.digitalsystemfroup.tipti.model;

import java.math.BigDecimal;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class ItemsSaldos {
	
	

	    @NotNull
	    private Integer saldo;
	    
	    @NotNull
	    private Integer saldominimo;
	    
	    private Long iditem;
	    
	    private String codigo;

		@NotNull
	    private BigDecimal precionoafiliado;
		
		@NotNull
	    private BigDecimal precioafiliado;

		public BigDecimal getPrecionoafiliado() {
			return precionoafiliado;
		}

		public void setPrecionoafiliado(BigDecimal precionoafiliado) {
			this.precionoafiliado = precionoafiliado;
		}

		public BigDecimal getPrecioafiliado() {
			return precioafiliado;
		}

		public void setPrecioafiliado(BigDecimal precioafiliado) {
			this.precioafiliado = precioafiliado;
		}

		

	

		public Integer getSaldo() {
			return saldo;
		}

		public void setSaldo(Integer saldo) {
			this.saldo = saldo;
		}

		public Integer getSaldominimo() {
			return saldominimo;
		}

		public void setSaldominimo(Integer saldominimo) {
			this.saldominimo = saldominimo;
		}

		public Long getIditem() {
			return iditem;
		}

		public void setIditem(Long iditem) {
			this.iditem = iditem;
		}

		public String getCodigo() {
			return codigo;
		}

		public void setCodigo(String codigo) {
			this.codigo = codigo;
		}

		public ItemsSaldos() {
			super();
			// TODO Auto-generated constructor stub
		}
	    
	    
	    
}
