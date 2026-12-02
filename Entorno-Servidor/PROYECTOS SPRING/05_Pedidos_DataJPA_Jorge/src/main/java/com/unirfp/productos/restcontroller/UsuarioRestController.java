package com.unirfp.productos.restcontroller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.unirfp.productos.modelo.entidades.Rol;
import com.unirfp.productos.modelo.entidades.Usuario;
import com.unirfp.productos.modelo.repository.RolRepository;
import com.unirfp.productos.modelo.repository.UsuarioRepository;

@RestController
@RequestMapping("/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioRestController {
	
	private UsuarioRepository urepo;
	private RolRepository rrepo;
	
	public UsuarioRestController(UsuarioRepository urepo,RolRepository rrepo) {
		this.urepo = urepo;
		this.rrepo = rrepo;
	} 
	
	@GetMapping("/")
	public List<Usuario> todos(){
		return urepo.findAll();
	}
	
	@GetMapping("/addrol/{idUsuario}/{rolName}")
	public ResponseEntity<?> addRol(@PathVariable int idUsuario, @PathVariable String rolName){
		
		Rol rol = rrepo.findByNombre(rolName);
		if (rol == null)
			return ResponseEntity.status(404).body("Rol no existe");
		
		Usuario usuario = urepo.findById(idUsuario).orElse(null);
		
		if(usuario == null)
			return ResponseEntity.status(404).body("Usuario no existe");
		
		usuario.addRol(rol);
		return ResponseEntity.status(201).body(urepo.save(usuario));
		
	
	}
	
	@GetMapping("/deleterol/{idUsuario}/{rolName}")
	public ResponseEntity<?> deleteRol(@PathVariable int idUsuario, @PathVariable String rolName){
		
		Rol rol = rrepo.findByNombre(rolName);
		if (rol == null)
			return ResponseEntity.status(404).body("Rol no existe");
		
		Usuario usuario = urepo.findById(idUsuario).orElse(null);
		
		if(usuario == null)
			return ResponseEntity.status(404).body("Usuario no existe");
		
		usuario.removeRol(rol);
		return ResponseEntity.status(201).body(urepo.save(usuario));
		
	
	}
	
	
	
}
