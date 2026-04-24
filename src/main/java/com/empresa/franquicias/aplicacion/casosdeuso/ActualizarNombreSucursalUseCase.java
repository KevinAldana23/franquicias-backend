package com.empresa.franquicias.aplicacion.casosdeuso;

import com.empresa.franquicias.dominio.modelo.Franquicia;
import com.empresa.franquicias.dominio.puertos.RepositorioFranquicia;
import reactor.core.publisher.Mono;

/**
 * Caso de uso para actualizar el nombre de una sucursal
 * 
 * Este caso de uso maneja la lógica para modificar el nombre
 * de una sucursal específica dentro de una franquicia.
 */
public class ActualizarNombreSucursalUseCase {

    private final RepositorioFranquicia repositorio;

    public ActualizarNombreSucursalUseCase(RepositorioFranquicia repositorio) {
        this.repositorio = repositorio;
    }

    /**
     * Ejecuta la actualización del nombre de una sucursal
     * 
     * @param franquiciaId ID de la franquicia
     * @param sucursalId ID de la sucursal a actualizar
     * @param nuevoNombre Nuevo nombre para la sucursal
     * @return Mono<Franquicia> con la franquicia actualizada
     */
    public Mono<Franquicia> ejecutar(String franquiciaId, String sucursalId, String nuevoNombre) {
        // Validaciones
        if (nuevoNombre == null || nuevoNombre.trim().isEmpty()) {
            return Mono.error(new IllegalArgumentException("El nombre de la sucursal no puede estar vacío"));
        }
        
        if (nuevoNombre.length() < 3 || nuevoNombre.length() > 100) {
            return Mono.error(new IllegalArgumentException("El nombre debe tener entre 3 y 100 caracteres"));
        }

        return repositorio.buscarPorId(franquiciaId)
            .switchIfEmpty(Mono.error(new IllegalStateException("No se encontró la franquicia con ID: " + franquiciaId)))
            .flatMap(franquicia -> {
                // Buscamos la sucursal
                var sucursalOpt = franquicia.buscarSucursalPorId(sucursalId);
                
                if (sucursalOpt.isEmpty()) {
                    return Mono.error(new IllegalStateException("No se encontró la sucursal con ID: " + sucursalId));
                }
                
                // Actualizamos el nombre
                sucursalOpt.get().setNombre(nuevoNombre.trim());
                return repositorio.guardar(franquicia);
            });
    }
}
