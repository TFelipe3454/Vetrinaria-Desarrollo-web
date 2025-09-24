package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.entitys.Dueño;
import com.example.demo.service.DueñoService;

@Controller
public class RegistroController {

    @Autowired
    private DueñoService dueñoService;

    // Mostrar formulario de registro
    @GetMapping("/registro")
    public String mostrarFormulario(Model model) {
        model.addAttribute("dueño", new Dueño());
        return "registro"; // tu registro.html
    }

    // Guardar usuario
    @PostMapping("/registro")
    public String registrarUsuario(@ModelAttribute Dueño dueño, Model model) {
        dueño.setRol("cliente"); // asigna rol por defecto
        dueñoService.save(dueño);
        model.addAttribute("mensaje", "Usuario creado correctamente");
        return "login"; // redirige al login después de registrarse
    }
}

