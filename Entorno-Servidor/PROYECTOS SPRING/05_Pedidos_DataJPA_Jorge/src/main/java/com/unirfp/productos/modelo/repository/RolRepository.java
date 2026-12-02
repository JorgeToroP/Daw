package com.unirfp.productos.modelo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.unirfp.productos.modelo.entidades.Rol;

public interface RolRepository extends JpaRepository<Rol, Integer>{
	
	Rol findByNombre(String nombre);

}
