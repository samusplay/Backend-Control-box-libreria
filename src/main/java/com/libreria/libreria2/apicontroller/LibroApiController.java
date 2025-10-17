package com.libreria.libreria2.apicontroller;

import com.libreria.libreria2.api.LibroApi;
import com.libreria.libreria2.model.LibroResponse;
import com.libreria.libreria2.service.LibroService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class LibroApiController implements LibroApi{
    private final LibroService libroService;
    //Devolvemos el Service
    @Override
    public ResponseEntity<List<LibroResponse>> listarLibros() {
        return ResponseEntity.ok(libroService.listar());
    }
}
