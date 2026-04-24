package com.empresa.franquicias.aplicacion.casosdeuso;

import com.empresa.franquicias.dominio.modelo.Franquicia;
import com.empresa.franquicias.dominio.modelo.Sucursal;
import com.empresa.franquicias.dominio.puertos.RepositorioFranquicia;
import reactor.core.publisher.Mono;

public class AgregarSucursalUseCase {

    private final RepositorioFranquicia repositorio;

    public AgregarSucursalUseCase(RepositorioFranquicia repositorio) {
        this.repositorio = repositorio;
    }

    public Mono<Franquicia> ejecutar(String franquiciaId, Sucursal sucursal) {
        return repositorio.buscarPorId(franquiciaId)
                .flatMap(franquicia -> {
                    franquicia.agregarSucursal(sucursal);
                    return repositorio.guardar(franquicia);
                });
    }
}