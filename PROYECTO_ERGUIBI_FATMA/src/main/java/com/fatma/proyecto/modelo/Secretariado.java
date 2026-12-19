package com.fatma.proyecto.modelo;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("SECRETARIADO")
public class Secretariado extends Empleado {
	
	// atributos
	private int numanios; 

    // constructor
	public Secretariado() {}
	
	
	public Secretariado(Long id, String nombre, String apellidos, String telefono, String email, String nifNie,
			String direccion) {
		super(id, nombre, apellidos, telefono, email, nifNie, direccion);
	}
	


    // getters y setters

    
	public int getNumAnios() {
		return numanios;
	}
	public void setNumAnios(int numAnios) {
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
