package com.empresa.franquicias.aplicacion.casosdeuso;

import com.empresa.franquicias.dominio.modelo.*;
import com.empresa.franquicias.dominio.puertos.RepositorioFranquicia;
import reactor.core.publisher.Mono;

public class AgregarProductoUseCase {

    private final RepositorioFranquicia repositorio;

    public AgregarProductoUseCase(RepositorioFranquicia repositorio) {
        this.repositorio = repositorio;
    }

    public Mono<Franquicia> ejecutar(String franquiciaId, String sucursalId, Producto producto) {

        return repositorio.buscarPorId(franquiciaId)
                .flatMap(franquicia -> {

                    franquicia.buscarSucursalPorId(sucursalId)
                            .ifPresent(s -> s.agregarProducto(producto));

                    return repositorio.guardar(franquicia);
                });
    }
}