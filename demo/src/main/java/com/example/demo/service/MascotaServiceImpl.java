package com.example.demo.service;

import java.util.Collection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entitys.Dueño;
import com.example.demo.entitys.Mascota;
import com.example.demo.repository.MascotaRepository;

@Service
public class MascotaServiceImpl implements MascotaService  {

    @Autowired
    MascotaRepository mascotaRepository;

    @Override
    public Mascota searchById(Long id) {
        return mascotaRepository.findById(id).get();
    }

    @Override
    public Collection<Mascota> searchAll() {
        return mascotaRepository.findAll();
    }

    @Override
    public void save(Mascota mascota) {
        mascotaRepository.save(mascota);
    }

    @Override
    public void deleteById(Long id) {
        mascotaRepository.deleteById(id);
    }

    @Override
    public void update(Mascota mascota) {
        mascotaRepository.save(mascota);
    }

    @Override
    public void deActivate(Long id) {
        Mascota mascota = mascotaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mascota no encontrada"));

        mascota.setEstado("INACTIVO");
        mascotaRepository.save(mascota);
    }

    @Override
    public List<Mascota> searchByDueño(Dueño dueño) {
        return mascotaRepository.searchByDueño(dueño);
    }
    
}
