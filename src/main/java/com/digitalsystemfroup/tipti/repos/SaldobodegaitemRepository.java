package com.digitalsystemfroup.tipti.repos;

import com.digitalsystemfroup.tipti.domain.Bodega;
import com.digitalsystemfroup.tipti.domain.Item;
import com.digitalsystemfroup.tipti.domain.Saldobodegaitem;


import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;


public interface SaldobodegaitemRepository extends JpaRepository<Saldobodegaitem, Long> {
	
	List<Saldobodegaitem> findByIditemAndIdbodega(Optional<Item> iditem, Optional<Bodega> idbodega);
	
}
