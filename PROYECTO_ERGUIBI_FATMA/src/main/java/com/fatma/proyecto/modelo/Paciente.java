package com.fatma.proyecto.modelo;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@Entity
@Table(name = "paciente")
public class Paciente {

	// atributos
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", updatable = false, nullable = false)
	private Long id;
	private String nombre;
	private LocalDate fechanac;
	private String telefono;
	private String email;
	private String direccion;
	private String nifnie;

	// Relación
	@OneToOne(cascade = CascadeType.ALL)
	private Historial historial;

	@OneToMany(mappedBy = "paciente", cascade = CascadeType.ALL)
	private Set<Tratamiento> tratamientos = new TreeSet<>(); 
	@Transient
	private Set<Alergia> alergias = new HashSet<>();

	// constructor
	public Paciente() {
	}

	public Paciente(Long id, String nombre, LocalDate fechanac, String telefono, String email, String direccion,
			String nifnie, Historial historial) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.fechanac = fechanac;
		this.telefono = telefono;
		this.email = email;
		this.direccion = direccion;
		this.nifnie = nifnie;
		this.historial = historial;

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

	public LocalDate getFechanac() {
		return fechanac;
	}

	public void setFechanac(LocalDate fechanac) {
		this.fechanac = fechanac;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getNifnie() {
		return nifnie;
	}

	public void setNifnie(String nifnie) {
		this.nifnie = nifnie;
	}

	public Historial getHistorial() {
		return historial;
	}

	public void setHistorial(Historial historial) {
		this.historial = historial;
	}

	public Set<Tratamiento> getTratamientos() {
		return tratamientos;
	}

	public void setTratamientos(Set<Tratamiento> tratamientos) {
		this.tratamientos = tratamientos;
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
		return "Paciente [id=" + id + ", nombre=" + nombre + ", fechanac=" + fechanac + ", telefono=" + telefono
				+ ", email=" + email + ", direccion=" + direccion + ", nifnie=" + nifnie + "]";
	}

	public void mostrarPaciente() {
		System.out.println("Paciente: ");
		System.out.println("id: " + id);
		System.out.println("nombre: " + nombre);
		System.out.println("fecha nacimiento: " + fechanac);
		System.out.println("teléfono: " + telefono);
		System.out.println("email: " + email);
		System.out.println("dirección: " + direccion);
		System.out.println("NIF/NIE: " + nifnie);
		System.out.println("Historial:");
		historial.mostrarHistorial();
		System.out.println("Tratamientos: ");
		for (Tratamiento t : tratamientos) {
			t.mostrarTratamiento();
		}
	}

}
