package com.libreria.libreria2.api;

import com.libreria.libreria2.model.AuthResponse;
import com.libreria.libreria2.model.LoginRequest;
import com.libreria.libreria2.model.RegistroRequest;
import com.libreria.libreria2.model.UsuarioResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/usuarios")
public interface UsuarioApi {
    // 201- Registra un usuario Nuevo
    @PostMapping("/registro")
    ResponseEntity<UsuarioResponse>registrar(@Valid @RequestBody RegistroRequest request);

    //200  Login luego devolvemos el JWT
    @PostMapping("/login")
    ResponseEntity<AuthResponse>login(@Valid @RequestBody LoginRequest request);

    //200 si el email esta libre
    @GetMapping("/disponible")
    ResponseEntity<Boolean>emailDisponible(@RequestParam String email);
    //200 obtiene un usuario por email
    @GetMapping("/por-email")
     ResponseEntity<UsuarioResponse>obtenerPorEmail(@RequestParam String email);
}
