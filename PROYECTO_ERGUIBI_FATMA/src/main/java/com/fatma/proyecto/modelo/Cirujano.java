package com.fatma.proyecto.modelo;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;

@Entity
@DiscriminatorValue("CIRUJANO")
public class Cirujano extends Empleado {

	@ManyToMany
    @JoinTable(
        name = "cirujano_especialidad",
        joinColumns = @JoinColumn(name = "empleado_id"),
        inverseJoinColumns = @JoinColumn(name = "especialidad_id")
    )
    private Set<Especialidad> especialidades = new HashSet<>();

    // constructor
	public Cirujano() {
		
	}

	public Cirujano(Long id, String nombre, String apellidos, String telefono, String email, String nifNie,
			String direccion) {
		super(id, nombre, apellidos, telefono, email, nifNie, direccion);
		
	}
	
	// getter y setters 
	public Set<Especialidad> getEspecialidades() {
        return especialidades;
    }

    public void setEspecialidades(Set<Especialidad> especialidades) {
        this.especialidades = especialidades;
    }
    
	//
	@Override
	public String getRol() {
	    return "CIRUJANO";
	}
	
}
