package com.example.demo.service;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entitys.Droga;
import com.example.demo.repository.DrogaRepository;

@Service
public class DrogaServiceImpl implements DrogaService {

    @Autowired
    private DrogaRepository drogaRepository;

    @Override
    public Droga searchById(Long id) {
        return drogaRepository.findById(id).orElse(null);
    }

    @Override
    public Collection<Droga> searchAll() {
        return drogaRepository.findAll();
    }

    @Override
    public void save(Droga droga) {
        drogaRepository.save(droga);
    }

    @Override
    public void deleteById(Long id) {
        drogaRepository.deleteById(id);
    }

    @Override
    public void update(Droga droga) {
        drogaRepository.save(droga);
    }
    
}
