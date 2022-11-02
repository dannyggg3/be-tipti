package com.digitalsystemfroup.tipti.repos;

import com.digitalsystemfroup.tipti.domain.Producto;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ProductoRepository extends JpaRepository<Producto, Long> {
	
	boolean existsByCodigoIgnoreCase(String codigo);
	
}
