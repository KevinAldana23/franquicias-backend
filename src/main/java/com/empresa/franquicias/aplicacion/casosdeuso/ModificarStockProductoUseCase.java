package com.empresa.franquicias.aplicacion.casosdeuso;

import com.empresa.franquicias.dominio.modelo.Franquicia;
import com.empresa.franquicias.dominio.puertos.RepositorioFranquicia;
import reactor.core.publisher.Mono;

public class ModificarStockProductoUseCase {

    private final RepositorioFranquicia repositorio;

    public ModificarStockProductoUseCase(RepositorioFranquicia repositorio) {
        this.repositorio = repositorio;
    }

    public Mono<Franquicia> ejecutar(String franquiciaId, String sucursalId, String productoId, Integer nuevoStock) {

        return repositorio.buscarPorId(franquiciaId)
                .flatMap(franquicia -> {

                    franquicia.buscarSucursalPorId(sucursalId)
                            .ifPresent(s -> 
                                s.getProductos().stream()
                                    .filter(p -> p.getId().equals(productoId))
                                    .findFirst()
                                    .ifPresent(p -> p.actualizarStock(nuevoStock))
                            );

                    return repositorio.guardar(franquicia);
                });
    }
}