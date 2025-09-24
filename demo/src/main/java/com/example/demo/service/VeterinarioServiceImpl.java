package com.example.demo.service;

import java.util.Collection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entitys.Veterinario;
import com.example.demo.repository.VeterinarioRepository;

@Service
public class VeterinarioServiceImpl implements VeterinarioService {

    @Autowired
    private VeterinarioRepository veterinarioRepository;

    @Override
    public Veterinario searchById(Long id) {
        return veterinarioRepository.findById(id).orElse(null);
    }
    

    @Override
    public Collection<Veterinario> searchAll() {
        return veterinarioRepository.findAll();
    }

    @Override
    public void save(Veterinario veterinario) {
        veterinarioRepository.save(veterinario);
    }

    @Override
    public void deleteById(Long id) {
        veterinarioRepository.deleteById(id);
    }

    @Override
    public void update(Veterinario veterinario) {
        veterinarioRepository.save(veterinario);
    }

    @Override
    public List<Veterinario> findAll() {
        return veterinarioRepository.findAll();
    }

    @Override
    public Veterinario login(String correo, String password) {
        return veterinarioRepository.findByCorreoAndPassword(correo, password);
    }

    
}
