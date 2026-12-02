package tema4.modelo.restcontroller;


import java.util.ArrayList;
import java.util.List;

import tema4.Application;
import tema4.modelo.javabean.Vehiculo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/vehiculos")
public class VehiculoController {
	
	private final Application application;
	private List<Vehiculo> inventario;
	
	public VehiculoController(Application application) {
		inventario = new ArrayList<>();
		cargarDatos();
		this.application = application;
	}
	
	private void cargarDatos() {
		inventario.add(new Vehiculo(1,"focus","ford",100.00,true));
		inventario.add(new Vehiculo(12,"mazda","locota",130.50,false));
		inventario.add(new Vehiculo(2,"citroen","C3",45.12,true));
		
	}
	//put actualizar
	
	//create
	@GetMapping("/")
	public List<Vehiculo> todos(){
		return inventario;
	}
	
	@PostMapping("/")
	public Vehiculo nuevoCoche(@RequestBody Vehiculo vehiculo) {
		if(inventario.contains(vehiculo))
			return null;
		inventario.addFirst(vehiculo);
		return vehiculo;
	}
	/*
	@GetMapping("/{idCoche}")
	public int budcarId(@PathVariable Integer idCoche) {
		return ((Vehiculo) inventario).getId();
		
	}
	*/
	@GetMapping("/{id}")
	public Vehiculo budcarId(@PathVariable Integer id) {
		for (Vehiculo vehiculo: inventario) {
			if (vehiculo.getId()==id)
				return vehiculo;
			
		}
			return null;
	}
	/*
	@PostMapping("/alquilar/{id}")
	public double cambiarEstado(@PathVariable Integer id) {
		for (Vehiculo  vehiculo: inventario) {
			if(vehiculo.getId()==id) {
				vehiculo.isAlquilado(true);
			}
		}
		
		
		//return VehiculoController.insert
	}
	
	*/
	
}
