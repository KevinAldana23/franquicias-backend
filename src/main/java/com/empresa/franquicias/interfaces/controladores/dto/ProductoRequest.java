package com.empresa.franquicias.interfaces.controladores.dto;

public class ProductoRequest {

    private String nombre;
    private Integer stock;

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo. Stock solicitado: " + stock);
        }
        this.stock = stock;
    }
}