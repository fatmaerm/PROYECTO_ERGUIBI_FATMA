package com.fatma.proyecto.modelo;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "medicamento")
public class Medicamento implements Serializable {

	private static final long serialVersionUID = 1L;

	// atributos
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", updatable = false, nullable = false)
	private Long id;
	private String nombre;
	private String principioactivo;
	private double dosismax;

	// constructor
	public Medicamento() {
	}

	public Medicamento(Long id, String nombre, String principioactivo, double dosismax) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.principioactivo = principioactivo;
		this.dosismax = dosismax;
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

	public String getPrincipioactivo() {
		return principioactivo;
	}

	public void setPrincipioactivo(String principioactivo) {
		this.principioactivo = principioactivo;
	}

	public double getDosismax() {
		return dosismax;
	}

	public void setDosismax(double dosismax) {
		this.dosismax = dosismax;
	}

	// método
	@Override
	public String toString() {
		return "Medicamento [id=" + id + ", nombre=" + nombre + ", principioactivo=" + principioactivo
				+ ", dosismax=" + dosismax + "]";
	}

	public void mostrarMedicamento() {
		System.out.println("  Medicamento:");
		System.out.println("id: " + id);
		System.out.println("nombre: " + nombre);
		System.out.println("principio activo: " + principioactivo);
		System.out.println("dosis máxima: " + dosismax);
	}

}