package com.micesun.backend2.entity;

import jakarta.persistence.*;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "categorias")
public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    // @OneToMany: Una categoría tiene muchos productos.
    // mappedBy: Indica que la relación se gestiona en el campo "categoria" de la clase Producto.
    // @JsonIgnore: Evita ciclos infinitos al convertir a JSON.
    @OneToMany(mappedBy = "categoria")
    @JsonIgnore
    private List<ProductoEntity> productos;

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public List<ProductoEntity> getProductos() { return productos; }
    public void setProductos(List<ProductoEntity> productos) { this.productos = productos; }
}