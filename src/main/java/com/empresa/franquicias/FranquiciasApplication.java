package com.empresa.franquicias;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * Clase principal de la aplicación de Franquicias
 * Esta es la puerta de entrada de la aplicación Spring Boot
 */
@SpringBootApplication
@ComponentScan(basePackages = "com.empresa.franquicias")
public class FranquiciasApplication {

    public static void main(String[] args) {
        SpringApplication.run(FranquiciasApplication.class, args);
    }

}
