package com.empresa.franquicias.aplicacion.casosdeuso;

import com.empresa.franquicias.dominio.modelo.Franquicia;
import com.empresa.franquicias.dominio.puertos.RepositorioFranquicia;
import reactor.core.publisher.Mono;

public class EliminarProductoUseCase {

    private final RepositorioFranquicia repositorio;

    public EliminarProductoUseCase(RepositorioFranquicia repositorio) {
        this.repositorio = repositorio;
    }

    public Mono<Franquicia> ejecutar(String franquiciaId, String sucursalId, String productoId) {

        return repositorio.buscarPorId(franquiciaId)
                .flatMap(franquicia -> {

                    franquicia.buscarSucursalPorId(sucursalId)
                            .ifPresent(s -> s.eliminarProducto(productoId));

                    return repositorio.guardar(franquicia);
                });
    }
}