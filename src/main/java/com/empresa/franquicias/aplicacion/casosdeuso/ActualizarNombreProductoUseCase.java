package com.empresa.franquicias.aplicacion.casosdeuso;

import com.empresa.franquicias.dominio.modelo.Franquicia;
import com.empresa.franquicias.dominio.puertos.RepositorioFranquicia;
import reactor.core.publisher.Mono;

/**
 * Caso de uso para actualizar el nombre de un producto
 * 
 * Este caso de uso maneja la lógica para modificar el nombre
 * de un producto específico dentro de una sucursal.
 */
public class ActualizarNombreProductoUseCase {

    private final RepositorioFranquicia repositorio;

    public ActualizarNombreProductoUseCase(RepositorioFranquicia repositorio) {
        this.repositorio = repositorio;
    }

    /**
     * Ejecuta la actualización del nombre de un producto
     * 
     * @param franquiciaId ID de la franquicia
     * @param sucursalId ID de la sucursal
     * @param productoId ID del producto a actualizar
     * @param nuevoNombre Nuevo nombre para el producto
     * @return Mono<Franquicia> con la franquicia actualizada
     */
    public Mono<Franquicia> ejecutar(String franquiciaId, String sucursalId, String productoId, String nuevoNombre) {
        // Validaciones
        if (nuevoNombre == null || nuevoNombre.trim().isEmpty()) {
            return Mono.error(new IllegalArgumentException("El nombre del producto no puede estar vacío"));
        }
        
        if (nuevoNombre.length() < 2 || nuevoNombre.length() > 50) {
            return Mono.error(new IllegalArgumentException("El nombre del producto debe tener entre 2 y 50 caracteres"));
        }

        return repositorio.buscarPorId(franquiciaId)
            .switchIfEmpty(Mono.error(new IllegalStateException("No se encontró la franquicia con ID: " + franquiciaId)))
            .flatMap(franquicia -> {
                // Buscamos la sucursal
                var sucursalOpt = franquicia.buscarSucursalPorId(sucursalId);
                
                if (sucursalOpt.isEmpty()) {
                    return Mono.error(new IllegalStateException("No se encontró la sucursal con ID: " + sucursalId));
                }
                
                var sucursal = sucursalOpt.get();
                
                // Buscamos el producto
                var productoOpt = sucursal.getProductos().stream()
                    .filter(p -> p.getId().equals(productoId))
                    .findFirst();
                
                if (productoOpt.isEmpty()) {
                    return Mono.error(new IllegalStateException("No se encontró el producto con ID: " + productoId));
                }
                
                // Actualizamos el nombre
                productoOpt.get().setNombre(nuevoNombre.trim());
                return repositorio.guardar(franquicia);
            });
    }
}
