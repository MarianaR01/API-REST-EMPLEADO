package com.example.services;

import java.util.List;

import com.example.entities.Correo;

public interface CorreoService {

    Correo findById(int id);
    Correo save(Correo correo);
    void delete(Correo correo);
    List<Correo> findAll();

}
