package com.example.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.entities.Empleado;

@Repository
public interface EmpleadoDao extends JpaRepository<Empleado, Integer> {

    //Recupera todos los empleados paginados y ordenados.
    
    @SuppressWarnings("null")
    Page<Empleado> findAll(Pageable pageable);
    
}
