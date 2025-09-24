package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entitys.Tratamiento;
import com.example.demo.entitys.Mascota;
import com.example.demo.entitys.Veterinario;
import com.example.demo.entitys.Droga;
import com.example.demo.service.TratamientoService;
import com.example.demo.service.MascotaService;
import com.example.demo.service.VeterinarioService;
import com.example.demo.service.DrogaService;

import java.util.Collection;

@Controller
@RequestMapping("/tratamiento")
public class TratamientoController {

    @Autowired
    private TratamientoService tratamientoService;

    @Autowired
    private MascotaService mascotaService;

    @Autowired
    private VeterinarioService veterinarioService;

    @Autowired
    private DrogaService drogaService;

    @GetMapping()
    public String mostrarTratamientos(Model model) {
        Collection<Tratamiento> tratamientos = tratamientoService.searchAll();
        model.addAttribute("tratamientos", tratamientos);
        return "mostrar_todos_los_tratamientos";
    }

    @GetMapping("/add")
    public String mostrarFormularioCrear(Model model) {
        Tratamiento tratamiento = new Tratamiento();
        Collection<Mascota> mascotas = mascotaService.searchAll();
        Collection<Veterinario> veterinarios = veterinarioService.searchAll();
        Collection<Droga> drogas = drogaService.searchAll();

        model.addAttribute("tratamiento", tratamiento);
        model.addAttribute("mascotas", mascotas);
        model.addAttribute("veterinarios", veterinarios);
        model.addAttribute("drogas", drogas);

        return "crear_tratamiento";
    }

    @PostMapping("/add")
    public String agregarTratamiento(@ModelAttribute("tratamiento") Tratamiento tratamiento) {
        tratamientoService.save(tratamiento);
        return "redirect:/tratamiento";
    }

    @GetMapping("/update/{id}")
    public String editarTratamiento(@PathVariable Long id, Model model) {
        Tratamiento tratamiento = tratamientoService.searchById(id);
        Collection<Mascota> mascotas = mascotaService.searchAll();
        Collection<Veterinario> veterinarios = veterinarioService.searchAll();
        Collection<Droga> drogas = drogaService.searchAll();

        model.addAttribute("tratamiento", tratamiento);
        model.addAttribute("mascotas", mascotas);
        model.addAttribute("veterinarios", veterinarios);
        model.addAttribute("drogas", drogas);

        return "crear_tratamiento";
    }

    @GetMapping("/delete/{id}")
    public String eliminarTratamiento(@PathVariable Long id) {
        tratamientoService.deleteById(id);
        return "redirect:/tratamiento";
    }
}
