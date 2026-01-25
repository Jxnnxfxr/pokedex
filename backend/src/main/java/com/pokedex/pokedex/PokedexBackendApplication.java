package com.pokedex.pokedex;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada del backend.
 *
 * Este proyecto se ha preparado para que sea "documentable":
 * - Estructura típica de un backend real
 * - Endpoints CRUD claros
 * - Conexión a Mongo Atlas por configuración
 *
 * Si en clase no se puede ejecutar, igualmente sirve para capturas y explicación.
 */
@SpringBootApplication
public class PokedexBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(PokedexBackendApplication.class, args);
    }
}
