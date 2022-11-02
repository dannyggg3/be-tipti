package com.digitalsystemfroup.tipti.repos;

import com.digitalsystemfroup.tipti.domain.Documento;
import org.springframework.data.jpa.repository.JpaRepository;


public interface DocumentoRepository extends JpaRepository<Documento, Long> {
}
