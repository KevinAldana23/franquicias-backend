package com.empresa.franquicias.configuracion;

import com.empresa.franquicias.aplicacion.casosdeuso.*;
import com.empresa.franquicias.dominio.puertos.RepositorioFranquicia;
import com.empresa.franquicias.infraestructura.adaptadores.RepositorioFranquiciaMongoDB;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;

/**
 * Configuración de beans para inyección de dependencias
 */
@Configuration
public class ConfiguracionAplicacion {

    @Bean
    public CrearFranquiciaUseCase crearFranquiciaUseCase(RepositorioFranquicia repositorio) {
        return new CrearFranquiciaUseCase(repositorio);
    }

    @Bean
    public AgregarSucursalUseCase agregarSucursalUseCase(RepositorioFranquicia repositorio) {
        return new AgregarSucursalUseCase(repositorio);
    }

    @Bean
    public AgregarProductoUseCase agregarProductoUseCase(RepositorioFranquicia repositorio) {
        return new AgregarProductoUseCase(repositorio);
    }

    @Bean
    public EliminarProductoUseCase eliminarProductoUseCase(RepositorioFranquicia repositorio) {
        return new EliminarProductoUseCase(repositorio);
    }

    @Bean
    public ModificarStockProductoUseCase modificarStockProductoUseCase(RepositorioFranquicia repositorio) {
        return new ModificarStockProductoUseCase(repositorio);
    }

    @Bean
    public ObtenerProductoMaxStockUseCase obtenerProductoMaxStockUseCase(RepositorioFranquicia repositorio) {
        return new ObtenerProductoMaxStockUseCase(repositorio);
    }

    @Bean
    public ActualizarNombreFranquiciaUseCase actualizarNombreFranquiciaUseCase(RepositorioFranquicia repositorio) {
        return new ActualizarNombreFranquiciaUseCase(repositorio);
    }

    @Bean
    public ActualizarNombreSucursalUseCase actualizarNombreSucursalUseCase(RepositorioFranquicia repositorio) {
        return new ActualizarNombreSucursalUseCase(repositorio);
    }

    @Bean
    public ActualizarNombreProductoUseCase actualizarNombreProductoUseCase(RepositorioFranquicia repositorio) {
        return new ActualizarNombreProductoUseCase(repositorio);
    }

    @Bean
    public ListarFranquiciasUseCase listarFranquiciasUseCase(RepositorioFranquicia repositorio) {
        return new ListarFranquiciasUseCase(repositorio);
    }
}
