package com.fatma.proyecto.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fatma.proyecto.modelo.Empleado;
import com.fatma.proyecto.repositorios.EmpleadoRepository;

@Service
public class EmpleadoService {

	@Autowired
	private EmpleadoRepository empleadoRepository;

	// empleado
	private Empleado empleadoLogueado;

	public Empleado save(Empleado entity) {
		return empleadoRepository.save(entity);
	}

	public Empleado update(Empleado entity) {
		return empleadoRepository.save(entity);
	}

	public void delete(Empleado entity) {
		empleadoRepository.delete(entity);
	}

	public void delete(Long id) {
		empleadoRepository.deleteById(id);
	}

	public Empleado find(Long id) {
		return empleadoRepository.findById(id).get();
	}

	public List<Empleado> findAll() {
		return empleadoRepository.findAll();
	}

	public boolean authenticate(String username, String password) {
		Empleado empleado = this.findByUsername(username);
		if (empleado == null) {
			return false;
		} else {
			if (password.equals(empleado.getPassword())) {
				empleadoLogueado = empleado;
				return true;
			} else
				return false;
		}
	}

	public Empleado findByUsername(String username) {
		return empleadoRepository.findByUsername(username);
	}

	public void deleteInBatch(List<Empleado> empleados) {
		empleadoRepository.deleteAll(empleados);
	}

	public Empleado getEmpleadoLogueado() {
		return empleadoLogueado;
	}

	public void logout() {
		empleadoLogueado = null;
	}

}
