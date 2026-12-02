package com.unirfp.tft.modelo.entidades;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "idRasgo")
//-------------------JPA----------------

@Entity
@Table(name = "RASGOS")
public class Rasgo implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id  //PK
	@GeneratedValue(strategy = GenerationType.IDENTITY)  //auto_increment
	@Column(name = "ID_RASGO")
	private Integer idRasgo;
	
	private String nombre;  //columna nombre: no hace falta @Column
	private String descripcion;
	
	
}
