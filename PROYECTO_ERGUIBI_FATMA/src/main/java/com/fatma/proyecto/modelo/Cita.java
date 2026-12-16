package com.fatma.proyecto.modelo;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "cita")
public class Cita {
	//atributos
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		@Column(name = "id", updatable = false, nullable = false)
		protected Long id;
		protected LocalDateTime fechahora;
		protected String anotaciones;
		
		//Relación
		@ManyToOne
		protected Tratamiento tratamiento;

		// constructor
		public Cita() {
		}

		public Cita(Long id, LocalDateTime fechahora, String anotaciones, Tratamiento tratamiento) {
			super();
			this.id = id;
			this.fechahora = fechahora;
			this.anotaciones = anotaciones;
			this.tratamiento = tratamiento;
		}
		
		// getters y setters

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public LocalDateTime getFechahora() {
			return fechahora;
		}

		public void setFechahora(LocalDateTime fechahora) {
			this.fechahora = fechahora;
		}

		public String getAnotaciones() {
			return anotaciones;
		}

		public void setAnotaciones(String anotaciones) {
			this.anotaciones = anotaciones;
		}

		public Tratamiento getTratamiento() {
			return tratamiento;
		}

		public void setTratamiento(Tratamiento tratamiento) {
			this.tratamiento = tratamiento;
		}

		// método

		@Override
		public String toString() {
			return "Cita [id=" + id + ", fechahora=" + fechahora + ", anotaciones=" + anotaciones + "]";
		}
		public void mostrarCita() {
			System.out.println("Cita : ");
			System.out.println("id: " + id);
			System.out.println("fecha y hora: " + fechahora);
			System.out.println("anotaciones: " + anotaciones);
		}

}
