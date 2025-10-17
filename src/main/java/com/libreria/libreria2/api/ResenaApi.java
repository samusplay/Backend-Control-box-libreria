package com.libreria.libreria2.api;

import com.libreria.libreria2.model.CrearResenaRequest;
import com.libreria.libreria2.model.ResenaResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/reseñas")
public interface ResenaApi {

    @PostMapping("/crear")
    ResponseEntity<ResenaResponse>crear(@Valid @RequestBody CrearResenaRequest request);

    @GetMapping("/por-libro/{libroId}")
    ResponseEntity<List<ResenaResponse>>listarPorLibro(@PathVariable Long libroId);

    @GetMapping("/por-usuario/{usuarioId}")
    ResponseEntity<List<ResenaResponse>>listarPorUsuario(@PathVariable Long usuarioId);
}
