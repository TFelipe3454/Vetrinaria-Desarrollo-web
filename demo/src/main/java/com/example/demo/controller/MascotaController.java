package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.entitys.Dueño;
import com.example.demo.entitys.Mascota;
import com.example.demo.service.MascotaService;

import jakarta.servlet.http.HttpSession;

import org.springframework.web.bind.annotation.PostMapping;



@RequestMapping("/mascota")
@Controller
public class MascotaController {

    @Autowired
    MascotaService mascotaService;

    org.slf4j.Logger  log = org.slf4j.LoggerFactory.getLogger(MascotaController.class);

    @GetMapping()
    public String mostrarMascotas(Model model) {
        model.addAttribute("mascotas", mascotaService.searchAll()); 
        return "mostrar_todas_las_mascotas"; 
    }



    @GetMapping("/{id}")
    public String getMethodName(Model model, @PathVariable("id") Long identificador) {

        Mascota mascota = mascotaService.searchById(identificador);

        model.addAttribute("mascota", mascota);
        return "mostrar_mascota";
    }


    @GetMapping("/delete/{id}")
    public void getMethodName(@PathVariable Long id) {

        mascotaService.deleteById(id);
    }

    @GetMapping("/add")
    public String mostrarFormularioCrear(Model model, HttpSession session) {
        Mascota mascota = new Mascota("", "", 0, 0, "", "", null, null);

        // Recuperar el dueño de la sesión
        Dueño dueño = (Dueño) session.getAttribute("dueño");

        // Asignar dueño a la mascota
        mascota.setDueño(dueño);

        model.addAttribute("mascota", mascota);
        return "crear_mascota";
    }

    @PostMapping("/add")
    public String agregarMascota(@ModelAttribute("mascota") Mascota mascota, HttpSession session) {
        Dueño dueño = (Dueño) session.getAttribute("dueño");

        if (dueño != null) {
            mascota.setDueño(dueño);
            mascotaService.save(mascota);
            return "redirect:/index";
        }

        // Si no hay dueño en sesión, redirigir a login u otra página
        return "redirect:/login";
    }



    @GetMapping("/update/{id}")
    public String getMethodName(@PathVariable Long id, Model model) {

        Mascota mascota = mascotaService.searchById(id);

        model.addAttribute("mascota", mascota);

        return "crear_mascota";
    }


    @GetMapping("/mascota/desactivar/{id}")
    public String desactivarMascota(@PathVariable Long id) {
        mascotaService.deActivate(id);
        return "redirect:/index";
    }
    
    
    
    
}

 