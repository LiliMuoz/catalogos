package com.codeup.catalogo.infraestructura.adaptador.entrada.rest;

import com.codeup.catalogo.infraestructura.dto.AuthResponseDTO;
import com.codeup.catalogo.infraestructura.dto.LoginRequestDTO;
import com.codeup.catalogo.infraestructura.dto.RegisterRequestDTO;
import com.codeup.catalogo.infraestructura.seguridad.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador REST para autenticación.
 */
@RestController
@RequestMapping("/auth")
public class AuthRestAdapter {
    
    private final AuthService authService;
    
    public AuthRestAdapter(AuthService authService) {
        this.authService = authService;
    }
    
    @PostMapping("/register")
    public ResponseEntity<AuthResponseDTO> register(@Valid @RequestBody RegisterRequestDTO request) {
        AuthResponseDTO response = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@Valid @RequestBody LoginRequestDTO request) {
        AuthResponseDTO response = authService.login(request);
        return ResponseEntity.ok(response);
    }
}

