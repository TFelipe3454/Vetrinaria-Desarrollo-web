package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.entitys.Dueño;
import com.example.demo.entitys.Mascota;
import com.example.demo.service.MascotaService;

import jakarta.servlet.http.HttpSession;

@Controller
public class IndexController {

    @Autowired
    private MascotaService mascotaService;
    @GetMapping("/index")
    public String index(Model model, HttpSession session) {
        Dueño dueño = (Dueño) session.getAttribute("dueño");

        if (dueño != null) {
            List<Mascota> mascotas = mascotaService.searchByDueño(dueño);
            model.addAttribute("dueño", dueño);
            model.addAttribute("mascotas", mascotas);
        }

        return "index";
    }


    @GetMapping("/mascota/desactivar/{id}")
    public String desactivarMascota(@PathVariable Long id) {
        mascotaService.deActivate(id);
        return "redirect:/index";
    }
    public String mostrarIndex(Model model) {
        model.addAttribute("mascotas", mascotaService.searchAll());
        return "index";
    }
}
