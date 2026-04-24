package com.empresa.franquicias.dominio.modelo;

import org.springframework.data.annotation.Id;
import java.util.UUID;

public class Producto {

    @Id
    private String id;
    private String nombre;
    private Integer stock;

    public Producto(String nombre, Integer stock) {
        this.id = UUID.randomUUID().toString();
        this.nombre = nombre;
        this.stock = stock;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public Integer getStock() {
        return stock;
    }

    public void actualizarStock(Integer nuevoStock) {
        if (nuevoStock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo. Stock actual: " + this.stock + ", Stock solicitado: " + nuevoStock);
        }
        this.stock = nuevoStock;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}