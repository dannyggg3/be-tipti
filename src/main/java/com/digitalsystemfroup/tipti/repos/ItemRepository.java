package com.digitalsystemfroup.tipti.repos;

import com.digitalsystemfroup.tipti.domain.Empresa;
import com.digitalsystemfroup.tipti.domain.Item;
import com.digitalsystemfroup.tipti.domain.Producto;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;


public interface ItemRepository extends JpaRepository<Item, Long> {
	
	List<Item> findByIdproducto(Producto producto);

}
