package com.example.demo.entitys;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import com.example.demo.repository.DueñoRepository;
import com.example.demo.repository.MascotaRepository;
import com.example.demo.repository.VeterinarioRepository;
import com.example.demo.repository.DrogaRepository;

import jakarta.transaction.Transactional;
import java.util.Random;

@Component
@Transactional
public class DatabaseInit implements ApplicationRunner {

    @Autowired
    DueñoRepository dueñoRepository;

    @Autowired
    MascotaRepository mascotaRepository;

    @Autowired
    VeterinarioRepository veterinarioRepository;

    @Autowired
    DrogaRepository drogaRepository;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        Random random = new Random();

        // Crear dueños y mascotas
        for (int i = 1; i <= 50; i++) {
            Dueño dueño = new Dueño(
                "Dueño " + i,
                "dueno" + i + "@gmail.com",
                "30000000" + i,
                "cedula" + i,
                "pass" + i
            );
            dueñoRepository.save(dueño);

            for (int j = 1; j <= 2; j++) {
                Mascota mascota = new Mascota(
                    "Mascota_" + i + "_" + j,
                    "Raza_" + j,
                    random.nextInt(15) + 1,
                    random.nextInt(40) + 5,
                    "Enfermedad_" + j,
                    "foto" + j + ".jpg",
                    dueño, "ACTIVA"
                );
                mascotaRepository.save(mascota);
            }
        }

        // Crear administrador
        Dueño admin = new Dueño("Administrador", "admin@mail.com", "123456789", "99999999", "password123");
        admin.setRol("admin");
        dueñoRepository.save(admin);

        // Crear 3 veterinarios
        Veterinario vet1 = new Veterinario("Dr. Juan Pérez", "Cardiología", "vet1.jpg", 0, "12345678", "JuanPer@gmail.com","pass1");
        Veterinario vet2 = new Veterinario("Dra. Laura Gómez", "Dermatología", "vet2.jpg", 0, "87654321", "LauGom@gmail.com","pass2");
        Veterinario vet3 = new Veterinario("Dr. Carlos Ruiz", "Cirugía", "vet3.jpg", 0, "11223344", "CarRui@gmail.com", "pass3");
        veterinarioRepository.save(vet1);
        veterinarioRepository.save(vet2);
        veterinarioRepository.save(vet3);

        // Crear 3 drogas
        Droga droga1 = new Droga("Antibiótico A", 10.0f, 15.0f, 100, 0);
        Droga droga2 = new Droga("Analgésico B", 5.0f, 8.0f, 200, 0);
        Droga droga3 = new Droga("Vacuna C", 20.0f, 30.0f, 50, 0);
        drogaRepository.save(droga1);
        drogaRepository.save(droga2);
        drogaRepository.save(droga3);
    }
}
