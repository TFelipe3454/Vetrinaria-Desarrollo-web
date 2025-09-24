    package com.example.demo.controller;

    import java.util.Collection;
    import java.util.List;

    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.stereotype.Controller;
    import org.springframework.ui.Model;
    import org.springframework.web.bind.annotation.GetMapping;
    import org.springframework.web.bind.annotation.ModelAttribute;
    import org.springframework.web.bind.annotation.PostMapping;
    import org.springframework.web.bind.annotation.RequestMapping;

    import com.example.demo.entitys.Droga;
    import com.example.demo.entitys.Dueño;
    import com.example.demo.entitys.Mascota;
    import com.example.demo.entitys.Tratamiento;
    import com.example.demo.entitys.Veterinario;
    import com.example.demo.service.DrogaService;
    import com.example.demo.service.MascotaService;
    import com.example.demo.service.TratamientoService;
    import com.example.demo.service.VeterinarioService;

    import jakarta.servlet.http.HttpSession;

    @Controller
    @RequestMapping("/citas")
    public class CitaController {

        @Autowired
        private MascotaService mascotaService;

        @Autowired
        private VeterinarioService veterinarioService;

        @Autowired
        private DrogaService drogaService;

        @Autowired
        private TratamientoService tratamientoService;

        // 👉 GET: mostrar formulario
        @GetMapping("/add")
        public String mostrarFormularioCita(Model model, HttpSession session) {
            Tratamiento tratamiento = new Tratamiento();

            Dueño dueño = (Dueño) session.getAttribute("dueño");
            if (dueño == null) {
                return "redirect:/login";
            }

            List<Mascota> mascotasDelDueño = mascotaService.searchByDueño(dueño);
            List<Veterinario> veterinarios = veterinarioService.findAll();
            Collection<Droga> drogas = drogaService.searchAll();

            model.addAttribute("tratamiento", tratamiento);
            model.addAttribute("mascotas", mascotasDelDueño);
            model.addAttribute("veterinarios", veterinarios);
            model.addAttribute("drogas", drogas);
            model.addAttribute("dueño", dueño);

            return "crear_cita"; // 👈 debe coincidir con tu archivo .html
        }

        // 👉 POST: guardar tratamiento
        @PostMapping("/add")
        public String guardarCita(@ModelAttribute("tratamiento") Tratamiento tratamiento, HttpSession session) {
            Dueño dueño = (Dueño) session.getAttribute("dueño");

            if (dueño == null) {
                return "redirect:/login";
            }

            // Aquí podrías validar que la mascota realmente pertenezca al dueño
            tratamientoService.save(tratamiento);

            return "redirect:/index"; // o redirige a la lista de citas si tienes una
        }
    }
