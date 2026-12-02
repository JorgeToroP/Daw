package com.unirfp.productos.modelo.entidades;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@EqualsAndHashCode(of = "idUsuario")
@Builder

@Entity
@Table(name="USUARIOS")
public class Usuario {
	

	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_USUARIO")
	private Integer idusuario; //id_usuario int not null auto_increment primary key,
	private String username; //varchar(12) not null unique,
	private String password; // text not null,
	private String nombre;  //varchar(100) not null,
	private String enabled; // char(1) default '1',
	@Column(name = "FECHA_ALTA")
	private LocalDate fechaAlta; //fecha_alta date,
	
	//uni-directional many-to-many association to Perfile
		@ManyToMany
		@JoinTable(
				name="USUARIO_ROLES"
				, joinColumns={
					@JoinColumn(name="ID_USUARIO")
					}
				, inverseJoinColumns={
					@JoinColumn(name="ID_ROL")
					}
				)
		
	private List<Rol> roles;
	
	public void addRol(Rol rol) {
		
		if (roles == null)
			roles = new ArrayList<>();
		roles.add(rol);
	}
	
	//eliminar rol
	public void removeRol(Rol rol) {
		
		if (roles == null)
			roles = new ArrayList<>();
		roles.remove(rol);
	}
	
	
}
