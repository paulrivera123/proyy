package com.micesun.backend2.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "estudiantes")
public class Estudiante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "nombre", nullable = false)
    private String nombre;
    private String correo;
    // Constructores, Getters y Setters necesarios
    public Estudiante() {}
    public Estudiante(String nombre, String correo) {
        this.nombre = nombre;
        this.correo = correo;
    }
    // ... getters/setters ...
}