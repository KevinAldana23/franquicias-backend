package com.empresa.franquicias.aplicacion.casosdeuso;

import com.empresa.franquicias.dominio.modelo.Franquicia;
import com.empresa.franquicias.dominio.puertos.RepositorioFranquicia;
import reactor.core.publisher.Mono;

public class ObtenerProductoMaxStockUseCase {

    private final RepositorioFranquicia repositorio;

    public ObtenerProductoMaxStockUseCase(RepositorioFranquicia repositorio) {
        this.repositorio = repositorio;
    }

    public Mono<Franquicia> ejecutar(String franquiciaId) {

        return repositorio.buscarPorId(franquiciaId)
                .map(franquicia -> {
                    franquicia.getSucursales().forEach(s -> {
                        s.obtenerProductoConMayorStock()
                         .ifPresent(p -> System.out.println("Sucursal: " + s.getNombre() + " Producto top: " + p.getNombre()));
                    });
                    return franquicia;
                });
    }
}