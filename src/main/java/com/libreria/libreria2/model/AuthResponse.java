package com.libreria.libreria2.model;

import lombok.AllArgsConstructor;
import lombok.Data;

//Respuesta de autententicacion
@Data
@AllArgsConstructor
public class AuthResponse {
    private String tokenType;
    private String accessToken;  // JWT
    private long   expiresIn;
    private UsuarioResponse user;
}
