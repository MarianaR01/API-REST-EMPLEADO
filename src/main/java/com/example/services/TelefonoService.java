package com.example.services;

import java.util.List;

import com.example.entities.Telefono;

public interface TelefonoService {

    Telefono findById(int id);
    Telefono save(Telefono telefono);
    void delete(Telefono telefono);
    List<Telefono> findAll();

}
