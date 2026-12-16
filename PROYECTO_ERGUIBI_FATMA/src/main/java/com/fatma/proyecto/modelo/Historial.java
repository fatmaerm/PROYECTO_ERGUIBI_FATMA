package com.fatma.proyecto.modelo;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "historial")
public class Historial {
	// atributos
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", updatable = false, nullable = false)
	private Long nhistorial;
	private String descripcion;

	// Relación
	@ManyToMany(cascade = CascadeType.ALL)
	@JoinTable(name = "historial_alergia", joinColumns = @JoinColumn(name = "historial_id"),inverseJoinColumns = @JoinColumn(name = "alergia_id"))
	private Set<Alergia> alergias = new HashSet<>();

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

	public Set<Alergia> getAlergias() {
		return alergias;
	}

	public void setAlergias(Set<Alergia> alergias) {
		this.alergias = alergias;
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