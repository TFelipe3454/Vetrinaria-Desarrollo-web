package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entitys.Veterinario;


@Repository
public interface VeterinarioRepository extends JpaRepository<Veterinario, Long>{
    Veterinario findByCorreoAndPassword(String correo, String password);
    
}
