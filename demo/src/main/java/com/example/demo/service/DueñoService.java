package com.example.demo.service;

import java.util.Collection;

import com.example.demo.entitys.Dueño;

public interface DueñoService {

    public Dueño searchById(Long id);

    public Collection<Dueño> searchAll();

    public Dueño login(String correo, String password);

    public void save(Dueño dueño);

    public void deleteById(Long id);

    public void update(Dueño dueño);

    public void findAll();
}
