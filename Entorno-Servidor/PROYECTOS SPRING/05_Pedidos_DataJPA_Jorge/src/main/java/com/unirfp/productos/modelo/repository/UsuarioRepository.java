package com.unirfp.productos.modelo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.unirfp.productos.modelo.entidades.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer>{
	
	Usuario findByUsernameAndPassword(String username, String password);
	

}
