package com.unirfp.tft.modelo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.unirfp.tft.modelo.entidades.Rasgo;

public interface RasgoRepository extends JpaRepository<Rasgo, Integer>{
	
	List<Rasgo> findByNombreContaining(String texto);
	
	
	
	
}
