package com.example.demo.service;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entitys.Dueño;
import com.example.demo.repository.DueñoRepository;


@Service
public class DueñoServiceImpl implements DueñoService {

    @Autowired
    private DueñoRepository dueñoRepository;


    @Override
    public Dueño searchById(Long id) {
        return dueñoRepository.findById(id).orElse(null);
    }

    @Override
    public Collection<Dueño> searchAll() {
        return dueñoRepository.findAll();
    }

    @Override
    public Dueño login(String correo, String password) {
        return dueñoRepository.findByCorreoAndPassword(correo, password);
    }

    @Override
    public void save(Dueño dueño) {
        dueñoRepository.save(dueño);
    }

    @Override
    public void deleteById(Long id) {
        dueñoRepository.deleteById(id);
        
    }

    @Override
    public void update(Dueño dueño) {
        dueñoRepository.save(dueño);
    }


    @Override
    public void findAll() {
        dueñoRepository.findAll();
    }
}