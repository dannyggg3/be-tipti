package com.digitalsystemfroup.tipti.repos;

import com.digitalsystemfroup.tipti.domain.Transaccion;
import org.springframework.data.jpa.repository.JpaRepository;


public interface TransaccionRepository extends JpaRepository<Transaccion, Long> {
}
