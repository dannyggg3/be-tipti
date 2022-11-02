package com.digitalsystemfroup.tipti.repos;

import com.digitalsystemfroup.tipti.domain.Usuario;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;


public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
	
	List<Usuario> findByUsuarioOrEmail(String usuario, String email);
}
