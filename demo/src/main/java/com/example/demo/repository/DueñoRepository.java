package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entitys.Dueño;


@Repository
public interface DueñoRepository extends JpaRepository<Dueño, Long>{
    Dueño findByCorreoAndPassword(String correo, String password);   
}