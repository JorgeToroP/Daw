package com.unirfp.tft.modelo.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.unirfp.tft.modelo.entidades.Campeon;
import com.unirfp.tft.modelo.repository.CampeonRepository;

@Service
public class CampeonServiceImpl implements CampeonService{



	private final CampeonRepository campeonRepository;
	
	public CampeonServiceImpl(CampeonRepository campeonRepository) {
		this.campeonRepository = campeonRepository;


	}

	
	@Override
	public List<Campeon> buscarTodos() {
		// TODO Auto-generated method stub
		return campeonRepository.findAll();
	}

	@Override
	public Campeon buscarUno(int idCampeon) {
		// TODO Auto-generated method stub
		return campeonRepository.findById(idCampeon).orElse(null);
	}

	@Override
	public List<Campeon> buscarPorCoste(int coste) {
		// TODO Auto-generated method stub
		return campeonRepository.findByCoste(coste);
	}

	@Override
	public List<Campeon> buscarPorRasgo(int idRasgo) {
		// TODO Auto-generated method stub
		return campeonRepository.findByRasgo_IdRasgo(idRasgo);
	}
/*
	@Override
	public List<Campeon> buscarPorCosteMinimo(int coste) {
		// TODO Auto-generated method stub
		
		return campeonRepository.findByCosteIsLessThanEqual(coste);
	}
	*/
	
	@Override
	public List<Campeon> buscarPorCosteMinimo(int coste){
		return campeonRepository.findByCosteGreaterThanEqual(coste);
	}
	

	@Override
	public List<Campeon> buscarPorVidaEntre(int minimo, int maximo) {
		// TODO Auto-generated method stub
		return campeonRepository.findByVidaBetween(minimo, maximo);
	}

	@Override
	public List<Campeon> buscarPorNombreRasgo(String nombreRasgo) {
	
		return campeonRepository.buscarPorNombreRasgo(nombreRasgo);
		 
	}
	
	
	
	
	
////////////////////////////////////////////////////////////////////////////	
	// Intenta:
	//  guarda el campeón (id null -> INSERT) y devuélvelo
	//Si algo sale mal:
	//  muestra el error por consola
	//  devuelve null
	
	
	@Override
	public Campeon insertOne(Campeon campeon) {
		// TODO Auto-generated method stub
		try{
			return campeonRepository.save(campeon);
		}catch (Exception e) {
			System.out.println("Imposible Insertar" + e.getMessage()); // e.getMessage me ayudara a depurar
			return null;
		}
		
		
	}
	
////////////////////////////////////////////////////////////////////////////////////////////////	
	// Si el campeón que me pasan YA existe en la tabla de campeones:
	//  	guárdalo (como ya existe, save hace UPDATE)
	//Si no:
	//  	devuelve null
	
	@Override
	public Campeon updateOne(Campeon campeon) {
		// TODO Auto-generated method stub
		if (campeonRepository.existsById(campeon.getIdCampeon())) {
			return campeonRepository.save(campeon);
			 
		} else 
			return null;
	}
////////////////////////////////////////////////////////////////////////////////////////////////
	// Si existe un campeón con ese id en la tabla de campeones:
	//  	bórralo
	//  	devuelve verdadero
	//	Si no:
	//  	devuelve falso
	
	@Override
	public boolean deleteOne(int idCampeon) {
	
		if(campeonRepository.existsById(idCampeon)) {
			campeonRepository.deleteById(idCampeon);
			return true;
		}else 
			return false;	
	}

}
