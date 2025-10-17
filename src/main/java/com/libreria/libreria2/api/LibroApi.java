package com.libreria.libreria2.api;

import com.libreria.libreria2.model.LibroResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
//Firma de Nuestra Api
@RequestMapping("/libros")
public interface LibroApi {

    @GetMapping("/listar")
    ResponseEntity<List<LibroResponse>> listarLibros();
}
