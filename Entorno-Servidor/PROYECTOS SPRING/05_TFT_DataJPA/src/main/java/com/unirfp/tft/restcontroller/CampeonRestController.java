package com.unirfp.tft.restcontroller;

import java.util.List;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;   // trae todas las anotaciones web de golpe

import com.unirfp.tft.modelo.entidades.Campeon;

import com.unirfp.tft.modelo.service.CampeonService;

@RestController  // "Soy el camarero: atiendo peticiones HTTP y respondo en JSON"
@RequestMapping("/campeones")  // Todas mis URLs empiezan por /campeones
@CrossOrigin(origins = "*")       // Acepto peticiones de cualquier web (un front en Angular, React...)
public class CampeonRestController {    

    private final CampeonService campeonService;

    public CampeonRestController(CampeonService campeonService) {
        this.campeonService = campeonService;
    }

    // GET /campeones/
    @GetMapping("/")
    public List<Campeon> todos() {
        return campeonService.buscarTodos();
    }
	
    // Get /camepones /coste/4
    @GetMapping("/coste/{coste}")
    public List<Campeon> porCoste(@PathVariable int coste){
    	return campeonService.buscarPorCoste(coste);
    }
    
    // PUT /campeones/ + json con idCampeon
    @PutMapping("/")
    public ResponseEntity<?> modificar(@RequestBody Campeon campeon){
    	Campeon modificado = campeonService.updateOne(campeon);
    	if(modificado != null) {
    		return ResponseEntity.ok(modificado);
    	}return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe ese campeon");
    }
    
    //7 Endpoints
    
	// get / campeones/      metodo buscarUno
    
    @GetMapping("/{idCampeon}")
    public ResponseEntity<?> buscarUno(@PathVariable int idCampeon){
    	Campeon buscarCampeonPorId =  campeonService.buscarUno(idCampeon);
    	if  (buscarCampeonPorId != null) 
    		return ResponseEntity.ok(buscarCampeonPorId);
    	return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe ese ID");
    }
    
    //buscarPorRasgo
    
    @GetMapping("/rasgo/{idRasgo}")
    public List<Campeon> buscarPorRasgo(@PathVariable int idRasgo){
    	
    	return campeonService.buscarPorRasgo(idRasgo);
    	/*
    	 
    	Campeon buscarRasgo = campeonService.buscarPorRasgo(idRasgo);
    	if buscarRasgo != null
    			return ResponseEntity.ok(buscarRasgo);
    	return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Rasgo no encontrado");
    	*/
    }
    
    
    //buscarPorCosteMinimo
    
    @GetMapping("/coste-minimo/{coste}")
    public List<Campeon> buscarPorCosteMinimo(@PathVariable int coste){
    	return campeonService.buscarPorCosteMinimo(coste);   	
    }
    
    //buscarporVidaEntre
    @GetMapping("/vida/{minimo}/{maximo}")
    public List<Campeon> buscarPorVidaEntre(@PathVariable int minimo, @PathVariable int maximo){
		return campeonService.buscarPorVidaEntre(minimo, maximo);
    }
    
    
    //buscarPorNombreRasgo
    @GetMapping("/nombre-rasgo/{nombre}")
    public List<Campeon> buscarPorNombreRasgo(@PathVariable String nombre){
		return campeonService.buscarPorNombreRasgo(nombre);
    	
    }
    
    //insertOne
    @PostMapping("/")
    public ResponseEntity<?> insertOne(@RequestBody Campeon campeon){
    	campeon.setIdCampeon(null);
    	Campeon guardado = campeonService.insertOne(campeon);
    	if(guardado != null)
    		return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    	return ResponseEntity.badRequest().body("No se ha podido insertar");
    }
    
    /*
    //delete
    // DELETE /campeones/3
    // Coge el id de la URL
    // Pídele al servicio que borre ese campeón
    // Si lo ha borrado (el servicio devuelve true):
    //      responde 200 con un mensaje "Campeón eliminado"
    // Si no (devuelve false):
    //      responde 404 con un mensaje "No existe ese campeón"
   */
    @DeleteMapping("/{idCampeon}")
    public ResponseEntity<?> deleteOne (@PathVariable int idCampeon){
    	if (campeonService.deleteOne(idCampeon)){
    		return ResponseEntity.status(HttpStatus.OK).body("Campeon Eliminado");
    	}else 
    	//return ResponseEntity.badRequest().body("No existe campeon");
    	    return ResponseEntity.status(HttpStatus.OK).body("No existe campeon");
    }
      
    
    
}
