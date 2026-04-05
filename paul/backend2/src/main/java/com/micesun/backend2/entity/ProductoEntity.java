package com.micesun.backend2.entity;
import jakarta.persistence.*;
@Entity
@Table(name = "productos")
public class ProductoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;
    private Double precio;
    private Long cantidad;
    private String marca;

    // --- CAMBIO AQUÍ ---
    @ManyToOne // Muchos productos pertenecen a UNA categoría
    @JoinColumn(name = "categoria_id") // Nombre de la columna física en Postgres
    private Categoria categoria;

    // Constructor vacío (Obligatorio para JPA)
    public ProductoEntity() {}

    // Constructor para facilitar la creación
    public ProductoEntity(String nombre, Double precio, Long cantidad,
                          String marca) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        this.marca = marca;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }
    public Long getCantidad() { return cantidad; }
    public void setCantidad(Double cantidad) { this.precio = cantidad; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    //lo nuevo
    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }

}