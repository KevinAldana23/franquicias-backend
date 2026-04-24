package com.empresa.franquicias.aplicacion.casosdeuso;

import com.empresa.franquicias.dominio.modelo.Franquicia;
import com.empresa.franquicias.dominio.puertos.RepositorioFranquicia;
import reactor.core.publisher.Mono;

/**
 * Caso de uso para actualizar el nombre de una franquicia
 * 
 * Este caso de uso encapsula la lógica de negocio para modificar
 * el nombre de una franquicia existente, manteniendo la integridad
 * del sistema y aplicando validaciones necesarias.
 */
public class ActualizarNombreFranquiciaUseCase {

    private final RepositorioFranquicia repositorio;

    public ActualizarNombreFranquiciaUseCase(RepositorioFranquicia repositorio) {
        this.repositorio = repositorio;
    }

    /**
     * Ejecuta la actualización del nombre de una franquicia
     * 
     * @param franquiciaId ID de la franquicia a actualizar
     * @param nuevoNombre Nuevo nombre para la franquicia
     * @return Mono<Franquicia> con la franquicia actualizada
     * @throws IllegalArgumentException si el nuevo nombre es inválido
     * @throws IllegalStateException si la franquicia no existe
     */
    public Mono<Franquicia> ejecutar(String franquiciaId, String nuevoNombre) {
        // Validaciones de negocio
        if (nuevoNombre == null || nuevoNombre.trim().isEmpty()) {
            return Mono.error(new IllegalArgumentException("El nombre de la franquicia no puede estar vacío"));
        }
        
        if (nuevoNombre.length() < 3 || nuevoNombre.length() > 100) {
            return Mono.error(new IllegalArgumentException("El nombre debe tener entre 3 y 100 caracteres"));
        }

        return repositorio.buscarPorId(franquiciaId)
            .switchIfEmpty(Mono.error(new IllegalStateException("No se encontró la franquicia con ID: " + franquiciaId)))
            .flatMap(franquicia -> {
                // Actualizamos el nombre
                franquicia.setNombre(nuevoNombre.trim());
                return repositorio.guardar(franquicia);
            });
    }
}
