package com.fatma.proyecto.modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "tratamiento")
public class Tratamiento implements Comparable <Tratamiento> {

	// atributos
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", updatable = false, nullable = false)
	private Long id;
	private String nombre;
	private LocalDate fechaini = LocalDate.now();
	private boolean consentimiento = false;

	//Relación

	@ManyToOne
	private Paciente paciente; // CARGA PESADA
	@OneToMany(mappedBy = "tratamiento", cascade = CascadeType.ALL)
	private List<Cita> citas = new ArrayList<>();

	// constructor
	public Tratamiento() {}

	public Tratamiento(Long id, String nombre, LocalDate fechaini, boolean consentimiento, Paciente paciente) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.fechaini = fechaini;
		this.consentimiento = consentimiento;
		this.paciente = paciente;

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

	public LocalDate getFechaini() {
		return fechaini;
	}

	public void setFechaini(LocalDate fechaini) {
		this.fechaini = fechaini;
	}

	public boolean isConsentimiento() {
		return consentimiento;
	}

	public void setConsentimiento(boolean consentimiento) {
		this.consentimiento = consentimiento;
	}

	public Paciente getPaciente() {
		return paciente;
	}

	public void setPaciente(Paciente paciente) {
		this.paciente = paciente;
	}

	public List<Cita> getCitas() {
		return citas;
	}

	public void setCitas(List<Cita> citas) {
		this.citas = citas;
	}

	// Método
	@Override
	public String toString() {
		return "Tratamiento [id=" + id + ", nombre=" + nombre + ", fechaini=" + fechaini + ", consentimiento="
				+ consentimiento + "]";
	}

	public void mostrarTratamiento() {
		System.out.println("Tratamiento: ");
		System.out.println("id: " + id);
		System.out.println("nombre: " + nombre);
		System.out.println("fecha inicio: " + fechaini);
		System.out.println("consentimiento: " + consentimiento);
		for (Cita cita : citas) {
			cita.mostrarCita();
		}
	}
    
	// 
	@Override
	public int compareTo(Tratamiento o) {
		return fechaini.compareTo(o.getFechaini());
	}

}
