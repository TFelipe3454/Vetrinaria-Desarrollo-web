package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entitys.Droga;
import com.example.demo.service.DrogaService;

import java.util.Collection;

@Controller
@RequestMapping("/droga")
public class DrogaController {

    @Autowired
    private DrogaService drogaService;

    @GetMapping()
    public String mostrarDrogas(Model model) {
        Collection<Droga> drogas = drogaService.searchAll();
        model.addAttribute("drogas", drogas);
        return "mostrar_todas_las_drogas";
    }

    @GetMapping("/add")
    public String mostrarFormularioCrear(Model model) {
        Droga droga = new Droga();
        model.addAttribute("droga", droga);
        return "crear_droga";
    }

    @PostMapping("/add")
    public String agregarDroga(@ModelAttribute("droga") Droga droga) {
        drogaService.save(droga);
        return "redirect:/droga";
    }

    @GetMapping("/update/{id}")
    public String editarDroga(@PathVariable Long id, Model model) {
        Droga droga = drogaService.searchById(id);
        model.addAttribute("droga", droga);
        return "crear_droga";
    }

    @GetMapping("/delete/{id}")
    public String eliminarDroga(@PathVariable Long id) {
        drogaService.deleteById(id);
        return "redirect:/droga";
    }
}
