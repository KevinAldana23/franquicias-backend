package com.empresa.franquicias.dominio.puertos;

import com.empresa.franquicias.dominio.modelo.Franquicia;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Flux;

public interface RepositorioFranquicia {

    Mono<Franquicia> guardar(Franquicia franquicia);

    Mono<Franquicia> buscarPorId(String id);

    Flux<Franquicia> listar();
}