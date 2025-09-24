package com.example.demo.service;

import java.util.Collection;
import java.util.List;

import com.example.demo.entitys.Tratamiento;
import com.example.demo.entitys.Veterinario;

public interface TratamientoService {

    public Tratamiento searchById(Long id);

    public Collection<Tratamiento> searchAll();

    public void save(Tratamiento tratamiento);

    public void deleteById(Long id);

    public void update(Tratamiento tratamiento);

    List<Tratamiento> findByVeterinario(Veterinario veterinario);

}
