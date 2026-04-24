package com.empresa.franquicias.dominio.modelo;

import org.springframework.data.annotation.Id;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class Sucursal {

    @Id
    private String id;
    private String nombre;
    private List<Producto> productos;

    public Sucursal(String nombre) {
        this.id = UUID.randomUUID().toString();
        this.nombre = nombre;
        this.productos = new ArrayList<>();
    }

    public void agregarProducto(Producto producto) {
        this.productos.add(producto);
    }
    public void eliminarProducto(String productoId) {
        this.productos.removeIf(p -> p.getId().equals(productoId));
    }

    public Optional<Producto> obtenerProductoConMayorStock() {
        return productos.stream()
                .max((p1, p2) -> p1.getStock().compareTo(p2.getStock()));
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}