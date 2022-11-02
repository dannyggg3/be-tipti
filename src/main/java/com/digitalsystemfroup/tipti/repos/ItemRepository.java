package com.digitalsystemfroup.tipti.repos;

import com.digitalsystemfroup.tipti.domain.Item;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ItemRepository extends JpaRepository<Item, Long> {
	
	
}
