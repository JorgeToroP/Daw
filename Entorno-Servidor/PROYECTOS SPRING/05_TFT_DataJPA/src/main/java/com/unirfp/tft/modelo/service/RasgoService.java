package com.unirfp.tft.modelo.service;

import java.util.List;

import com.unirfp.tft.modelo.entidades.Rasgo;

public interface RasgoService {
	
	List<Rasgo> buscarTodos();
	Rasgo buscarUno(int idRasgo);
	List<Rasgo> buscarPorNombre(String texto);
	Rasgo insertOne(Rasgo rasgo);
	
}
