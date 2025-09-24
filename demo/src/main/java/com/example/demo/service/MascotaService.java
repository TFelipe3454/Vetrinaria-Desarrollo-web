package com.example.demo.service;

import java.util.Collection;
import java.util.List;

import com.example.demo.entitys.Dueño;
import com.example.demo.entitys.Mascota;

public interface MascotaService {
    
    public Mascota searchById(Long id);

    public Collection<Mascota> searchAll();

    public void save(Mascota mascota);

    public void deleteById(Long id);

    public void update(Mascota mascota);

    public void deActivate(Long id);

    public List<Mascota> searchByDueño(Dueño dueño);    
}
