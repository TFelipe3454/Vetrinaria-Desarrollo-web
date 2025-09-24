package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entitys.Dueño;
import com.example.demo.entitys.Veterinario;
import com.example.demo.service.DueñoService;
import com.example.demo.service.VeterinarioService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private DueñoService dueñoService;

    @Autowired
    private VeterinarioService veterinarioService;

    // Panel de administración
    @GetMapping()
    public String mostrarDashboard(Model model, HttpSession session) {
        // Obtener dueño de la sesión (administrador)
        Dueño dueño = (Dueño) session.getAttribute("dueño");

        // Agregar al modelo para Thymeleaf
        model.addAttribute("dueño", dueño);

        // Agregar listas
        model.addAttribute("dueños", dueñoService.searchAll());
        model.addAttribute("veterinarios", veterinarioService.searchAll());

        return "portal_admin"; // Ya envía both listas al mismo template
    }


    // ====================== DUEÑOS ======================
    @GetMapping("/editar_dueño/{id}")
    public String mostrarFormularioEdicionDueño(@PathVariable Long id, Model model) {
        Dueño dueño = dueñoService.searchById(id);
        model.addAttribute("dueño", dueño);
        return "editar_dueño";
    }

    @PostMapping("/editar_dueño")
    public String guardarEdicionDueño(Dueño dueño) {
        dueñoService.save(dueño);
        return "redirect:/admin";
    }

    // ====================== VETERINARIOS ======================
    @GetMapping("/editar_veterinario/{id}")
    public String mostrarFormularioEdicionVeterinario(@PathVariable Long id, Model model) {
        Veterinario vet = veterinarioService.searchById(id);
        model.addAttribute("veterinario", vet);
        return "editar_veterinario"; // Reutilizamos el mismo template para crear/editar
    }

    @PostMapping("/editar_veterinario")
    public String guardarEdicionVeterinario(Veterinario veterinario) {
        veterinarioService.save(veterinario);
        return "redirect:/admin";
    }

    // ====================== CREAR VETERINARIO ======================
    @GetMapping("/crear_veterinario")
    public String mostrarFormularioCrearVeterinario(Model model) {
        Veterinario vet = new Veterinario();
        model.addAttribute("veterinario", vet);
        return "editar_veterinario";
    }

    @PostMapping("/crear_veterinario")
    public String guardarNuevoVeterinario(Veterinario veterinario) {
        veterinarioService.save(veterinario);
        return "redirect:/admin";
    }
}
