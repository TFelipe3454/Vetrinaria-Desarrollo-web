package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entitys.Tratamiento;
import com.example.demo.entitys.Veterinario;

@Repository
public interface TratamientoRepository extends JpaRepository<Tratamiento, Long>{
    List<Tratamiento> findByVeterinario(Veterinario veterinario);
}
