package com.fatma.proyecto.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("ENFERMERIA")
public class Enfermeria extends Empleado{

	// atributos 
	@Column( length = 1)
	private Character categoria ;

	
	// constructor 
	public Enfermeria() {
		super();
	}


	public Enfermeria(Long id, String nombre, String apellidos, String telefono, String email, String nifnie,
			String direccion) {
		super(id, nombre, apellidos, telefono, email, nifnie, direccion);
		
		
	}

	// getters y setters
	
	public Character getCategoria() {
		return categoria;
	}


	public void setCategoria(Character categoria) {
		this.categoria = categoria;
	}
	
	
	
	//
	@Override
	public String getRol() {
	    return "ENFERMERIA";
	}


	
	
	

	
	
	
	
	
}
