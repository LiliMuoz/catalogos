package com.codeup.catalogo.infraestructura.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * Configuración de Swagger/OpenAPI para documentación de la API.
 */
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API Catálogo de Eventos y Venues")
                        .version("1.0.0")
                        .description("API REST para gestionar eventos y venues. " +
                                "Documentación generada automáticamente con Swagger/OpenAPI.")
                        .contact(new Contact()
                                .name("Catálogo API")
                                .email("info@catalogo.com")))
                .servers(List.of(
                        new Server().url("http://localhost:8080").description("Servidor de desarrollo")
                ));
    }
}

