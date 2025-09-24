package com.example.demo.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.entitys.Dueño;
import com.example.demo.service.DueñoService;

import jakarta.servlet.http.HttpSession;

import org.springframework.web.bind.annotation.PostMapping;



@RequestMapping("/dueño")
@Controller
public class DueñoController {

    @Autowired
    DueñoService dueñoService;

    org.slf4j.Logger  log = org.slf4j.LoggerFactory.getLogger(DueñoController.class);

    @GetMapping()
    public String mostrarDueños(Model model) {
        model.addAttribute("dueños", dueñoService.searchAll()); 
        return "mostrar_todos_los_duenios";  
    }

    @GetMapping("/{id}")
    public String getMethodName(Model model, @PathVariable("id") Long identificador) {

        Dueño dueño = dueñoService.searchById(identificador);

        model.addAttribute("dueño", dueño);
        return "mostrar_dueño";
    }


    @GetMapping("/delete/{id}")
    public String getMethodName(@PathVariable Long id) {

        dueñoService.deleteById(id);
        return "redirect:/dueño";
    }

    @PostMapping("/add")
    public String agregarDueño(@ModelAttribute("dueño") Dueño dueño) {


        dueñoService.save(dueño);
        
        return "redirect:/dueño";
    }

    @GetMapping("/update/{id}")
    public String getMethodName(@PathVariable Long id, Model model) {

        Dueño dueño = dueñoService.searchById(id);

        model.addAttribute("dueño", dueño);

        return "crear_dueño";
    }

    @PostMapping("/login")
    public String login(@ModelAttribute Dueño dueño, HttpSession session, Model model) {
        // Aquí usamos los datos que vienen del formulario
        Dueño dueñoEncontrado = dueñoService.login(dueño.getCorreo(), dueño.getPassword());

        if (dueñoEncontrado != null) {
            session.setAttribute("dueño", dueñoEncontrado); // ✅ guardamos en sesión
            return "redirect:/index"; // o a la página principal que quieras
        } else {
            model.addAttribute("error", "Correo o contraseña incorrectos");
            return "login"; // vuelve al login con mensaje de error
        }
    }

    @PostMapping("/update")
    public String actualizarDueño(@ModelAttribute("dueño") Dueño dueño) {
        Dueño existente = dueñoService.searchById(dueño.getId());
        if (existente != null) {
            existente.setNombre(dueño.getNombre());
            existente.setCorreo(dueño.getCorreo());
            existente.setCedula(dueño.getCedula());
            existente.setCelular(dueño.getCelular());
            // No tocar password aquí
            dueñoService.update(existente);
        }
        return "redirect:/dueño";
    }

    @GetMapping("/add")
    public String mostrarFormularioCrear(Model model) {
        Dueño dueño = new Dueño(); // Siempre existe un objeto
        model.addAttribute("dueño", dueño);
        return "crear_dueño";
    }


}
    
    
    
    
    
