package com.digitalsystemfroup.tipti.repos;

import com.digitalsystemfroup.tipti.domain.Persona;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PersonaRepository extends JpaRepository<Persona, Long> {

    boolean existsByIdentificacionIgnoreCase(String identificacion);

}
