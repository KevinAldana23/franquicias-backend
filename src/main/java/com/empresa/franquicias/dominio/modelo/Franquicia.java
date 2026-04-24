package com.empresa.franquicias.dominio.modelo;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Document(collection = "franquicias")
public class Franquicia {

    @Id
    private String id;  // ID único para MongoDB y negocio
    private String nombre;
    private List<Sucursal> sucursales;

    public Franquicia(String nombre) {
        this.nombre = nombre;
        this.sucursales = new ArrayList<>();
    }

    public void agregarSucursal(Sucursal sucursal) {
        this.sucursales.add(sucursal);
    }

    public Optional<Sucursal> buscarSucursalPorId(String idSucursal) {
        return sucursales.stream()
                .filter(s -> s.getId().equals(idSucursal))
                .findFirst();
    }

    public List<Sucursal> getSucursales() {
        return sucursales;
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