package com.example.demo.service;

import java.util.Collection;
import java.util.List;

import com.example.demo.entitys.Veterinario;

public interface VeterinarioService {

    public Veterinario searchById(Long id);

    public Collection<Veterinario> searchAll();

    public void save(Veterinario veterinario);

    public void deleteById(Long id);

    public void update(Veterinario veterinario);

    public List<Veterinario> findAll();

    public Veterinario login(String correo, String password);

    
}