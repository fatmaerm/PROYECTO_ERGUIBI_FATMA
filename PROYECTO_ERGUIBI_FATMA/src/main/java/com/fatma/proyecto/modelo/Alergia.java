
package com.fatma.proyecto.modelo;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "alergia")
public class Alergia implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	// atributos
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", updatable = false, nullable = false)
	private Long id;
	private String nombre;

	@ManyToOne
	private Medicamento medicamento;

	// lado inverso de la N:M con Historial
	@ManyToMany(cascade = CascadeType.ALL, mappedBy = "alergias")
	private Set<Historial> historiales = new HashSet<>();

	// constructor
	public Alergia() {
	}

	public Alergia(Long id, String nombre, Medicamento medicamento) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.medicamento = medicamento;
		
	}


	// getters y setters

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Medicamento getMedicamento() {
		return medicamento;
	}

	public void setMedicamento(Medicamento medicamento) {
		this.medicamento = medicamento;
	}

	// método

	@Override
	public String toString() {
		return "Alergia [id=" + id + ", nombre=" + nombre + "]";
	}

	//
	public void mostrarAlergia() {
		System.out.println("id: " + id);
		System.out.println("nombre: " + nombre);
		medicamento.mostrarMedicamento();
	}

}
