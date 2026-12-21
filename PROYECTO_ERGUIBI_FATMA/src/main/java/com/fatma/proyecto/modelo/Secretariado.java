package com.fatma.proyecto.modelo;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("SECRETARIADO")
public class Secretariado extends Empleado {
	
	// atributos
	private Integer numanios; 

    // constructor
	public Secretariado() {}
	
	
	public Secretariado(Integer numanios ,Long id, String nombre, String apellidos, String telefono, String email, String nifnie,
			String direccion) {
		super(id, nombre, apellidos, telefono, email, nifnie, direccion);
		
		this.numanios = numanios;
	}

    // getters y setters

	public Integer getNumAnios() {
		return numanios;
	}
	public void setNumAnios(Integer numAnios) {
		this.numanios = numAnios;
	}

	
	
	// Método
 
	@Override
	public String toString() {
		return "Secretariado [numAnios=" + numanios + "]";
	}
	
    //
	@Override
	public String getRol() {
	    return "SECRETARIADO";
	}

	




	
	
}
