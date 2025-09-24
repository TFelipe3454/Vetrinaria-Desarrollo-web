package com.example.demo.entitys;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "VETERINARIO_TABLE")
public class Veterinario {

    @Id
    @GeneratedValue
    private Long id;

    private String nombre;
    private String especialidad;
    private String foto;
    private int numeroAtenciones = 0;
    private String cedula;
    private String correo;
    private String password;

    public Veterinario() {}

    public Veterinario(String nombre, String especialidad, String foto, int numeroAtenciones, String cedula, String correo, String password) {
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.foto = foto;
        this.numeroAtenciones = numeroAtenciones;
        this.cedula = cedula;
        this.password = password;
        this.correo = correo;
    }

    
    // GETTERS
    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEspecialidad() { return especialidad; }
    public String getFoto() { return foto; }
    public int getNumeroAtenciones() { return numeroAtenciones; }
    public String getCedula() { return cedula; }
    public String getPassword() { return password; }

    // SETTERS
    public void setId(Long id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }
    public void setFoto(String foto) { this.foto = foto; }
    public void setNumeroAtenciones(int numeroAtenciones) { this.numeroAtenciones = numeroAtenciones; }
    public void setCedula(String cedula) { this.cedula = cedula; }
    public void setPassword(String password) { this.password = password; }


    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
}


    
    
