package com.digitalsystemfroup.tipti.repos;

import com.digitalsystemfroup.tipti.domain.Detalleprecio;
import com.digitalsystemfroup.tipti.domain.Item;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;


public interface DetalleprecioRepository extends JpaRepository<Detalleprecio, Long> {

    List<Detalleprecio> findByIditem(Item producto);

}
