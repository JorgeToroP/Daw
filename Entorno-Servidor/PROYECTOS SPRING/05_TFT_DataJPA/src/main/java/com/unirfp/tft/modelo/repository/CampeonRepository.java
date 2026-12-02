package com.unirfp.tft.modelo.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.unirfp.tft.modelo.entidades.Campeon;

public interface CampeonRepository extends JpaRepository<Campeon, Integer>{

	// ---------- QUERY METHODS: findBy + ATRIBUTO JAVA + palabra clave ----------
	
	// where coste = ?
    List<Campeon> findByCoste(Integer coste);

    // where nombre like '%texto%'
    List<Campeon> findByNombreContaining(String texto);

    // Navega dentro del objeto rasgo con "_": where id_rasgo = ?
    List<Campeon> findByRasgo_IdRasgo(Integer idRasgo);
    
    List<Campeon> findByCosteGreaterThanEqual(Integer coste);
    
  
    
    List<Campeon> findByCosteIsLessThanEqual(Integer coste);

    List<Campeon> findByVidaBetween(Integer minimo, Integer maximo);
    
    // ---------- @Query con JPQL ----------

    @Query("select c from Campeon c where c.rasgo.idRasgo = ?1")
    List<Campeon> buscarPorRasgo(Integer idRasgo);
    
    @Query("select c from Campeon c where c.rasgo.nombre = ?1 order by c.coste desc")
    List<Campeon> buscarPorNombreRasgo(String nombreRasgo);
    
   // @Query("select c from Campeon c where c.coste >= ?1 ")
   // List<Campeon> buscarPorCosteMayorIgual(Integer coste);
    
    
}
