package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import com.example.demo.entitys.Dueño;
import com.example.demo.entitys.Veterinario;
import com.example.demo.service.DueñoService;
import com.example.demo.service.VeterinarioService;

import jakarta.servlet.http.HttpSession;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    private final DueñoService dueñoService;
    private final VeterinarioService veterinarioService;

    public LoginController(DueñoService dueñoService, VeterinarioService veterinarioService) {
        this.dueñoService = dueñoService;
        this.veterinarioService = veterinarioService;
    }

    @GetMapping("/login")
    public String loginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String loginSubmit(@RequestParam String email,
                              @RequestParam String password,
                              HttpSession session,
                              Model model) {

        // 👉 Intentar login como Dueño
        Dueño dueño = dueñoService.login(email, password);
        if (dueño != null) {
            session.setAttribute("dueño", dueño); // 🔹 clave mantenida
            session.setAttribute("rol", "dueño");

            if ("admin".equalsIgnoreCase(dueño.getRol())) {
                return "redirect:/admin"; 
            } else {
                return "redirect:/index";
            }
        }

        // 👉 Intentar login como Veterinario
        Veterinario vet = veterinarioService.login(email, password);
        if (vet != null) {
            session.setAttribute("veterinario", vet); // 🔹 clave cambiada
            session.setAttribute("rol", "veterinario");
            return "redirect:/veterinario"; // panel veterinario
        }

        // 👉 Si no se encontró ninguno
        model.addAttribute("error", "Email o contraseña incorrectos");
        return "login";
    }
}
