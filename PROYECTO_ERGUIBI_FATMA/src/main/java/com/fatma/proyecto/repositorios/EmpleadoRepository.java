package com.fatma.proyecto.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fatma.proyecto.modelo.Empleado;



@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {

	Empleado findByUsername(String username);

}
