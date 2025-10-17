package com.libreria.libreria2.service;

import com.libreria.libreria2.model.AuthResponse;
import com.libreria.libreria2.model.LoginRequest;
import com.libreria.libreria2.model.RegistroRequest;
import com.libreria.libreria2.model.UsuarioResponse;

public interface UsuarioService {
    //Firmamos funcionalidades

    //Registro del Usuario
    UsuarioResponse registrar(RegistroRequest request);

    //Login luego devolveremos el JWT
    AuthResponse login(LoginRequest request);

    //Utilidades
    boolean emailDisponible(String email);
    UsuarioResponse obtenerPorEmail(String email);



}
