package com.libreria.libreria2.apicontroller;

import com.libreria.libreria2.api.UsuarioApi;
import com.libreria.libreria2.model.AuthResponse;
import com.libreria.libreria2.model.LoginRequest;
import com.libreria.libreria2.model.RegistroRequest;
import com.libreria.libreria2.model.UsuarioResponse;
import com.libreria.libreria2.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class UsuarioApiController implements UsuarioApi {
    private final UsuarioService usuarioService;
    @Override
    public ResponseEntity<UsuarioResponse> registrar(RegistroRequest request) {
        var resp = usuarioService.registrar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(resp);
    }

    @Override
    public ResponseEntity<AuthResponse> login(LoginRequest request) {
        var resp = usuarioService.login(request);
        return ResponseEntity.ok(resp);
    }

    @Override
    public ResponseEntity<Boolean> emailDisponible(String email) {
        return ResponseEntity.ok(usuarioService.emailDisponible(email));
    }

    @Override
    public ResponseEntity<UsuarioResponse> obtenerPorEmail(String email) {
        return ResponseEntity.ok(usuarioService.obtenerPorEmail(email));
    }
}
