package com.empresa.franquicias.aplicacion.casosdeuso;

import com.empresa.franquicias.dominio.modelo.Franquicia;
import com.empresa.franquicias.dominio.puertos.RepositorioFranquicia;
import reactor.core.publisher.Flux;

/**
 * Caso de uso para listar todas las franquicias
 * 
 * Este caso de uso obtiene todas las franquicias del sistema
 * utilizando programación reactiva con Flux para manejar
 * múltiples resultados de manera eficiente.
 */
public class ListarFranquiciasUseCase {

    private final RepositorioFranquicia repositorio;

    public ListarFranquiciasUseCase(RepositorioFranquicia repositorio) {
        this.repositorio = repositorio;
    }

    /**
     * Ejecuta la consulta de todas las franquicias
     * 
     * @return Flux<Franquicia> con todas las franquicias del sistema
     */
    public Flux<Franquicia> ejecutar() {
        return repositorio.listar();
    }
}
