package com.empresa.franquicias.interfaces.controladores;

import com.empresa.franquicias.aplicacion.casosdeuso.*;
import com.empresa.franquicias.dominio.modelo.*;
import com.empresa.franquicias.interfaces.controladores.dto.*;

import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Flux;


@RestController
@RequestMapping("/api/franquicias")
public class FranquiciaControlador {

    // Endpoint de prueba
    @GetMapping("/test")
    public Mono<String> test() {
        return Mono.just("API de Franquicias funcionando!");
    }

    private final CrearFranquiciaUseCase crearFranquiciaUseCase;
    private final AgregarSucursalUseCase agregarSucursalUseCase;
    private final AgregarProductoUseCase agregarProductoUseCase;
    private final EliminarProductoUseCase eliminarProductoUseCase;
    private final ModificarStockProductoUseCase modificarStockProductoUseCase;
    private final ObtenerProductoMaxStockUseCase obtenerProductoMaxStockUseCase;
    private final ActualizarNombreFranquiciaUseCase actualizarNombreFranquiciaUseCase;
    private final ActualizarNombreSucursalUseCase actualizarNombreSucursalUseCase;
    private final ActualizarNombreProductoUseCase actualizarNombreProductoUseCase;
    private final ListarFranquiciasUseCase listarFranquiciasUseCase;
    
    public FranquiciaControlador(
            CrearFranquiciaUseCase crearFranquiciaUseCase,
            AgregarSucursalUseCase agregarSucursalUseCase,
            AgregarProductoUseCase agregarProductoUseCase,
            EliminarProductoUseCase eliminarProductoUseCase,
            ModificarStockProductoUseCase modificarStockProductoUseCase,
            ObtenerProductoMaxStockUseCase obtenerProductoMaxStockUseCase,
            ActualizarNombreFranquiciaUseCase actualizarNombreFranquiciaUseCase,
            ActualizarNombreSucursalUseCase actualizarNombreSucursalUseCase,
            ActualizarNombreProductoUseCase actualizarNombreProductoUseCase,
            ListarFranquiciasUseCase listarFranquiciasUseCase
                ) {
        this.crearFranquiciaUseCase = crearFranquiciaUseCase;
        this.agregarSucursalUseCase = agregarSucursalUseCase;
        this.agregarProductoUseCase = agregarProductoUseCase;
        this.eliminarProductoUseCase = eliminarProductoUseCase;
        this.modificarStockProductoUseCase = modificarStockProductoUseCase;
        this.obtenerProductoMaxStockUseCase = obtenerProductoMaxStockUseCase;
        this.actualizarNombreFranquiciaUseCase = actualizarNombreFranquiciaUseCase;
        this.actualizarNombreSucursalUseCase = actualizarNombreSucursalUseCase;
        this.actualizarNombreProductoUseCase = actualizarNombreProductoUseCase;
        this.listarFranquiciasUseCase = listarFranquiciasUseCase;
            }

    // 🔹 Listar todas las franquicias
    @GetMapping
    public Flux<Franquicia> listarTodasLasFranquicias() {
        return listarFranquiciasUseCase.ejecutar();
    }

    // 🔹 Crear franquicia
    @PostMapping
    public Mono<Franquicia> crearFranquicia(@RequestBody CrearFranquiciaRequest request) {

        Franquicia franquicia = new Franquicia(request.getNombre());

        return crearFranquiciaUseCase.ejecutar(franquicia);
    }

    // 🔹 Agregar sucursal
    @PostMapping("/{franquiciaId}/sucursales")
    public Mono<Franquicia> agregarSucursal(
            @PathVariable String franquiciaId,
            @RequestBody SucursalRequest request
    ) {

        Sucursal sucursal = new Sucursal(request.getNombre());

        return agregarSucursalUseCase.ejecutar(franquiciaId, sucursal);
    }

    // 🔹 Agregar producto
    @PostMapping("/{franquiciaId}/sucursales/{sucursalId}/productos")
    public Mono<Franquicia> agregarProducto(
            @PathVariable String franquiciaId,
            @PathVariable String sucursalId,
            @RequestBody ProductoRequest request
    ) {
        // Validación de stock no negativo antes de crear el objeto
        if (request.getStock() < 0) {
            return Mono.error(new IllegalArgumentException("El stock no puede ser negativo. Stock solicitado: " + request.getStock()));
        }

        Producto producto = new Producto(request.getNombre(), request.getStock());

        return agregarProductoUseCase.ejecutar(franquiciaId, sucursalId, producto);
    }

    // Eliminar producto
    @DeleteMapping("/{franquiciaId}/sucursales/{sucursalId}/productos/{productoId}")
    public Mono<Franquicia> eliminarProducto(
            @PathVariable String franquiciaId,
            @PathVariable String sucursalId,
            @PathVariable String productoId
    ) {
        return eliminarProductoUseCase.ejecutar(franquiciaId, sucursalId, productoId);
    }

    // Modificar stock de producto
    @PutMapping("/{franquiciaId}/sucursales/{sucursalId}/productos/{productoId}/stock")
    public Mono<Franquicia> modificarStock(
            @PathVariable String franquiciaId,
            @PathVariable String sucursalId,
            @PathVariable String productoId,
            @RequestBody Integer nuevoStock
    ) {
        // Validación de stock no negativo
        if (nuevoStock < 0) {
            return Mono.error(new IllegalArgumentException("El stock no puede ser negativo. Stock solicitado: " + nuevoStock));
        }
        
        return modificarStockProductoUseCase.ejecutar(franquiciaId, sucursalId, productoId, nuevoStock);
    }

    // Obtener producto con mayor stock por sucursal
    @GetMapping("/{franquiciaId}/productos-mayor-stock")
    public Mono<Franquicia> obtenerProductosMayorStock(@PathVariable String franquiciaId) {
        return obtenerProductoMaxStockUseCase.ejecutar(franquiciaId);
    }

    // Actualizar nombre de franquicia (PUNTO EXTRA)
    @PutMapping("/{franquiciaId}/nombre")
    public Mono<Franquicia> actualizarNombreFranquicia(
            @PathVariable String franquiciaId,
            @RequestBody String nuevoNombre
    ) {
        return actualizarNombreFranquiciaUseCase.ejecutar(franquiciaId, nuevoNombre);
    }

    // Actualizar nombre de sucursal (PUNTO EXTRA)
    @PutMapping("/{franquiciaId}/sucursales/{sucursalId}/nombre")
    public Mono<Franquicia> actualizarNombreSucursal(
            @PathVariable String franquiciaId,
            @PathVariable String sucursalId,
            @RequestBody String nuevoNombre
    ) {
        return actualizarNombreSucursalUseCase.ejecutar(franquiciaId, sucursalId, nuevoNombre);
    }

    // Actualizar nombre de producto (PUNTO EXTRA)
    @PutMapping("/{franquiciaId}/sucursales/{sucursalId}/productos/{productoId}/nombre")
    public Mono<Franquicia> actualizarNombreProducto(
            @PathVariable String franquiciaId,
            @PathVariable String sucursalId,
            @PathVariable String productoId,
            @RequestBody String nuevoNombre
    ) {
        return actualizarNombreProductoUseCase.ejecutar(franquiciaId, sucursalId, productoId, nuevoNombre);
    }
}