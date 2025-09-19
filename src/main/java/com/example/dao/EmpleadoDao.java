package com.example.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.entities.Empleado;

@Repository
public interface EmpleadoDao extends JpaRepository<Empleado, Integer> {

    //Recupera todos los empleados paginados y ordenados.
    
    @SuppressWarnings("null")
//     @Query(value = "select e from Empleado e left join fetch e.departamento " +
//                    "left join fetch e.telefonos left join fetch e.correos",
//            countQuery = "select count(e) from Empleado e left join e.departamento left join e.telefonos left join e.correos")
    public Page<Empleado> findAll(Pageable pageable);

    @SuppressWarnings("null")
//     @Query(value = "select e from Empleado e left join fetch e.departamento " +
//                    "left join fetch e.telefonos left join fetch e.correos")
    List<Empleado> findAll(Sort sort);

//     @Query("select e from Empleado e left join fetch e.departamento " +
//            "left join fetch e.telefonos left join fetch e.correos where e.id = :id")
    Empleado findById(int id);
    
}
