package com.codeup.catalogo.infraestructura.dto;

/**
 * DTO para respuesta de autenticación.
 */
public class AuthResponseDTO {
    
    private String token;
    private String username;
    private String type = "Bearer";
    
    public AuthResponseDTO() {
    }
    
    public AuthResponseDTO(String token, String username) {
        this.token = token;
        this.username = username;
    }
    
    public String getToken() {
        return token;
    }
    
    public void setToken(String token) {
        this.token = token;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
}

