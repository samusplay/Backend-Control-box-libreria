package com.libreria.libreria2.service;

import com.libreria.libreria2.model.LibroResponse;

import java.util.List;

public interface LibroService {
    //Firmamos la API
    List<LibroResponse>listar();
}
