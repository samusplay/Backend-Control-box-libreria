package com.libreria.libreria2.service;

import com.libreria.libreria2.model.CrearResenaRequest;
import com.libreria.libreria2.model.ResenaResponse;

import java.util.List;

public interface ResenaService {
    ResenaResponse crear(CrearResenaRequest request);

    List<ResenaResponse>listarPorLibro(Long libroId);

    List<ResenaResponse> listarPorUsuario(Long usuarioId);

}