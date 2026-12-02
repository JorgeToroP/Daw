package com.unirfp.tft.restcontroller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.unirfp.tft.modelo.entidades.Rasgo;
import com.unirfp.tft.modelo.service.RasgoService;

@RestController
@RequestMapping("/rasgos")
@CrossOrigin(origins = "*")
public class RasgoRestController {

    // Pedimos la INTERFAZ, no la Impl: bajo acoplamiento
    private final RasgoService rasgoService;

    public RasgoRestController(RasgoService rasgoService) {
        this.rasgoService = rasgoService;
    }

    // GET http://localhost:8088/rasgos/
    @GetMapping("/")
    public List<Rasgo> todos() {
        return rasgoService.buscarTodos();          // siempre 200, aunque la lista esté vacía
    }

    // GET http://localhost:8088/rasgos/2
    @GetMapping("/{idRasgo}")
    public ResponseEntity<?> uno(@PathVariable int idRasgo) {
        Rasgo rasgo = rasgoService.buscarUno(idRasgo);
        if (rasgo != null)
            return ResponseEntity.ok(rasgo);                                   // 200
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe ese rasgo"); // 404
    }

    
    
    // GET http://localhost:8088/rasgos/nombre/tir
    @GetMapping("/nombre/{texto}")
    public List<Rasgo> porNombre(@PathVariable String texto) {
        return rasgoService.buscarPorNombre(texto);
    }

    // POST http://localhost:8088/rasgos/   + JSON en el body
    
    
    
    
    @PostMapping("/")
    public ResponseEntity<?> alta(@RequestBody Rasgo rasgo) {
        rasgo.setIdRasgo(null);                     // forzamos INSERT: que nadie cuele un id
        Rasgo guardado = rasgoService.insertOne(rasgo);
        if (guardado != null)
            return ResponseEntity.status(HttpStatus.CREATED).body(guardado);   // 201
        return ResponseEntity.badRequest().body("No se ha podido insertar");   // 400
    }
    
    
    
    
    
    
    
    
    
}