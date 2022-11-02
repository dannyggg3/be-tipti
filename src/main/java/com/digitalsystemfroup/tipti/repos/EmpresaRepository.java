package com.digitalsystemfroup.tipti.repos;

import com.digitalsystemfroup.tipti.domain.Empresa;
import org.springframework.data.jpa.repository.JpaRepository;


public interface EmpresaRepository extends JpaRepository<Empresa, Long> {
}
