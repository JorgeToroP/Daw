package com.unirfp.tft.modelo.service;

import java.util.List;

import com.unirfp.tft.modelo.entidades.Campeon;

public interface CampeonService {
	
	//Consultas
	List<Campeon> buscarTodos();
	Campeon buscarUno(int idCampeon);
	List<Campeon> buscarPorCoste(int coste);
	List<Campeon> buscarPorRasgo(int idRasgo);
	List<Campeon> buscarPorCosteMinimo(int coste);
	List<Campeon> buscarPorVidaEntre(int minimo, int maximo);
	List<Campeon> buscarPorNombreRasgo(String nombreRasgo);
	
	//CRUD
	Campeon insertOne(Campeon campeon);
	Campeon updateOne(Campeon campeon);
	boolean deleteOne(int idCampeon);
	
	
	
}
