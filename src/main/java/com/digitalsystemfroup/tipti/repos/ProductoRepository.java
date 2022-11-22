package com.digitalsystemfroup.tipti.repos;

import com.digitalsystemfroup.tipti.domain.Empresa;
import com.digitalsystemfroup.tipti.domain.Producto;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;


public interface ProductoRepository extends JpaRepository<Producto, Long> {
	
	boolean existsByCodigoIgnoreCase(String codigo);
	
	List<Producto> findByCodigoAndIdempresa(String codigo, Optional<Empresa> idempresa);
	
}
