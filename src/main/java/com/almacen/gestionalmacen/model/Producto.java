package com.almacen.gestionalmacen.model;

import jakarta.persistence.*;

@Entity
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private Double precio;

    private Integer cantidad; // opcional, si quieres

    // Constructor vacío obligatorio para JPA
    public Producto() {}

    // Constructor que use todos los campos
    public Producto(String nombre, Double precio) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = 0; // si quieres valor por defecto
    }

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }

    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
}
