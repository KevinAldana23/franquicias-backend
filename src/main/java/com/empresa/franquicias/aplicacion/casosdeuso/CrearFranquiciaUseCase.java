package com.empresa.franquicias.aplicacion.casosdeuso;

import com.empresa.franquicias.dominio.modelo.Franquicia;
import com.empresa.franquicias.dominio.puertos.RepositorioFranquicia;
import reactor.core.publisher.Mono;

public class CrearFranquiciaUseCase {

    private final RepositorioFranquicia repositorio;

    public CrearFranquiciaUseCase(RepositorioFranquicia repositorio) {
        this.repositorio = repositorio;
    }

    public Mono<Franquicia> ejecutar(Franquicia franquicia) {
        return repositorio.guardar(franquicia);
    }
}