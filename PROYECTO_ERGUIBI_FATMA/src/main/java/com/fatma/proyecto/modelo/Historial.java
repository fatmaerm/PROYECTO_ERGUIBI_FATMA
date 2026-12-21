package com.fatma.proyecto.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;


@Embeddable
public class Historial {
	
	// atributos
	@Column(name = "num_historia", unique = true, length = 50)
	private Long nhistorial;
	@Column(name = "descripcion_historial", columnDefinition = "TEXT")
	private String descripcion;
	

	// constructor
	public Historial() {
	}

	public Historial(Long nhistorial, String descripcion) {
		super();
		this.nhistorial = nhistorial;
		this.descripcion = descripcion;
	}

	// getters y setters
	public Long getNhistorial() {
		return nhistorial;
	}
	
	public void setNhistorial(Long nhistorial) {
		this.nhistorial = nhistorial;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}


	// Método
	@Override
	public String toString() {
		return "Historial [nhistorial=" + nhistorial + ", descripcion=" + descripcion + "]";
	}

	public void mostrarHistorial() {
		System.out.println("Historial: " + nhistorial);
		System.out.println("Descripción: " + descripcion);

	}

}