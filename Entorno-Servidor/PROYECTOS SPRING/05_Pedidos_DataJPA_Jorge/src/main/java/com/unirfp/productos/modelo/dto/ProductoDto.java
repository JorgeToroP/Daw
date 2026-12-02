package com.unirfp.productos.modelo.dto;


import com.unirfp.productos.modelo.entidades. Producto;

public record ProductoDto(int codigoBarras, String descripcion,
		String marca, String nombreFamilia) {

	public static ProductoDto convertA(Producto pro) {
		ProductoDto pdto = new ProductoDto(
				pro.getCodigoBarras(),
				pro.getDescripcion(),
			    pro.getMarca(),
				pro.getFamilia()
				   .getNombre());
		return pdto;
	}
	
/*	
	public static ProductoDto convertA(Producto pro) {          // recibe la ficha completa
	    return new ProductoDto(
	            pro.getCodigoBarras(),                          // flecha 1
	            pro.getDescripcion(),                           // flecha 2
	            pro.getPrecioUnitario(),                        // flecha 3
	            pro.getFamilia().getNombre());                  // flecha 4: entra en familia y coge el nombre
	}  
	
	                                                         // devuelve la tarjeta resumen
	                                                         /// 
	                                                         /// 
	                        
	                                                          */
}