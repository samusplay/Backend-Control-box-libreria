package com.libreria.libreria2.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

//Modelo Para el Inicio de sesion
@Data
public class LoginRequest {
    @NotBlank(message = "El correo electronico es obligatorio")
    @Email(message = "El correo electronico no tiene un formato  valido")
    private String email;

    @NotBlank(message = "La contraseña es obligatoria")
    private String password;
}
