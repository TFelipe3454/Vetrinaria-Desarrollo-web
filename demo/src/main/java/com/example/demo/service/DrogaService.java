package com.example.demo.service;

import java.util.Collection;

import com.example.demo.entitys.Droga;

public interface DrogaService {

    public Droga searchById(Long id);

    public Collection<Droga> searchAll();

    public void save(Droga droga);

    public void deleteById(Long id);

    public void update(Droga droga);

    
}
