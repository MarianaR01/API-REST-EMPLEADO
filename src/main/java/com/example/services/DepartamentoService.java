package com.example.services;

import java.util.List;

import com.example.entities.Departamento;

public interface DepartamentoService {

    Departamento findById(int id);
    Departamento save(Departamento departamento);
    void delete(Departamento departamento);
    List<Departamento> findAll();

}
