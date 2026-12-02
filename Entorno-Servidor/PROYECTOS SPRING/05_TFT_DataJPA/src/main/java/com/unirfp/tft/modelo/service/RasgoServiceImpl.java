package com.unirfp.tft.modelo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.unirfp.tft.modelo.entidades.Rasgo;
import com.unirfp.tft.modelo.repository.RasgoRepository;


@Service
public class RasgoServiceImpl implements RasgoService{
	
	private final RasgoRepository rasgoRepository;

	public RasgoServiceImpl(RasgoRepository rasgoRepository) {
		this.rasgoRepository = rasgoRepository;
	}
	
	
	@Override
	public List<Rasgo> buscarTodos() {
		// TODO Auto-generated method stub
		return rasgoRepository.findAll();   //Heredado
	}

	@Override
	public Rasgo buscarUno(int idRasgo) {
		// TODO Auto-generated method stub
		return rasgoRepository.findById(idRasgo).orElse(null);
	}

	@Override
	public List<Rasgo> buscarPorNombre(String texto) {
		// TODO Auto-generated method stub
		return rasgoRepository.findByNombreContaining(texto);
	}

	@Override
	public Rasgo insertOne(Rasgo rasgo) {
		// TODO Auto-generated method stub
		
		try {
			return rasgoRepository.save(rasgo);
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return null;
		}
		
	}



}
