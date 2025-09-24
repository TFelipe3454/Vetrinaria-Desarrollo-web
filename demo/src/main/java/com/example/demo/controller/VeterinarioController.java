package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entitys.Tratamiento;
import com.example.demo.entitys.Veterinario;
import com.example.demo.service.TratamientoService;
import com.example.demo.service.VeterinarioService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/veterinario")
public class VeterinarioController {

    @Autowired
    private VeterinarioService veterinarioService;

    @Autowired
    private TratamientoService tratamientoService;

    // 🔹 1. Listar todos los veterinarios (solo para admin, por ejemplo)
    @GetMapping("/list")
    public String mostrarVeterinarios(Model model) {
        model.addAttribute("veterinarios", veterinarioService.searchAll());
        return "mostrar_todos_los_veterinarios";
    }

    // 🔹 2. Mostrar un veterinario específico
    @GetMapping("/{id}")
    public String mostrarVeterinario(Model model, @PathVariable Long id) {
        Veterinario veterinario = veterinarioService.searchById(id);
        model.addAttribute("veterinario", veterinario);
        return "mostrar_veterinario";
    }

    // 🔹 3. Formulario para crear
    @GetMapping("/add")
    public String mostrarFormularioCrear(Model model) {
        Veterinario veterinario = new Veterinario();
        model.addAttribute("veterinario", veterinario);
        return "crear_veterinario";
    }

    // Guardar nuevo veterinario
    @PostMapping("/add")
    public String agregarVeterinario(@ModelAttribute("veterinario") Veterinario veterinario) {
        veterinarioService.save(veterinario);
        return "redirect:/veterinario/list";
    }

    // 🔹 4. Editar veterinario
    @GetMapping("/update/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Veterinario veterinario = veterinarioService.searchById(id);
        model.addAttribute("veterinario", veterinario);
        return "crear_veterinario"; // reutiliza formulario
    }

    // Guardar edición
    @PostMapping("/update")
    public String actualizarVeterinario(@ModelAttribute("veterinario") Veterinario veterinario) {
        veterinarioService.save(veterinario);
        return "redirect:/veterinario/list";
    }

    // 🔹 5. Eliminar veterinario
    @GetMapping("/delete/{id}")
    public String eliminarVeterinario(@PathVariable Long id) {
        veterinarioService.deleteById(id);
        return "redirect:/veterinario/list";
    }

    // 🔹 6. Panel del veterinario logueado
    @GetMapping()
    public String mostrarDashboard(Model model, HttpSession session) {
        // Obtener veterinario logueado desde la sesión
        Veterinario veterinario = (Veterinario) session.getAttribute("veterinario");

        if (veterinario == null) {
            return "redirect:/login"; // Si no hay sesión, redirigir al login
        }

        // Consultar tratamientos de ese veterinario
        List<Tratamiento> tratamientos = tratamientoService.findByVeterinario(veterinario);

        // Pasar datos al modelo
        model.addAttribute("veterinario", veterinario);
        model.addAttribute("tratamientos", tratamientos);

        // 👇 aquí estaba el error, debe coincidir con el HTML real
        return "panel_veterinario";
    }
}
