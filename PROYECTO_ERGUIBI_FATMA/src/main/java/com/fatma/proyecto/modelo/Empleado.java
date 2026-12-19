package com.fatma.proyecto.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@Entity
@Table(name = "empleado")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "rol", discriminatorType = DiscriminatorType.STRING)
public class Empleado {
	
	 // atributos
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false, nullable = false)
    protected Long id; 
	@Column(nullable = false, length = 100)
    protected String nombre; 
	@Column(nullable = false, length = 150)
    protected String apellidos; 
	@Column(length = 15)
    protected String telefono; 
	@Column(length = 100)
    protected String email;
	@Column(nullable = false, unique = true, length = 20)
    protected String nifnie; 
	@Column(length = 255)
    protected String direccion;
	@Column(nullable = false, unique = true, length = 50)
    protected String username;
	@Column(nullable = false, length = 100)
    protected String password;
	
     //constructor 
    
    public Empleado () {}
	public Empleado(Long id, String nombre, String apellidos, String telefono, String email, String nifnie,
			String direccion) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.telefono = telefono;
		this.email = email;
		this.nifnie = nifnie;
		this.direccion = direccion;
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
	public String getApellidos() {
		return apellidos;
	}
	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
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
	public String getNifnie() {
		return nifnie;
	}
	public void setNifnie(String nifnie) {
		this.nifnie = nifnie;
	}
	public String getDireccion() {
		return direccion;
	}
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
  
	
	//
	@Transient
	public String getRol() {
	    return "";
	}
	
	
	
    
    
}
