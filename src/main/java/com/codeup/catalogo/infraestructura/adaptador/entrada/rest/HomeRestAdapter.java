package com.codeup.catalogo.infraestructura.adaptador.entrada.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Adaptador de entrada REST para la página de inicio.
 */
@RestController
public class HomeRestAdapter {

    @GetMapping("/")
    public String home() {
        return "API Catalogo - Arquitectura Hexagonal. " +
               "Usa /events o /venues para interactuar.";
    }
}

