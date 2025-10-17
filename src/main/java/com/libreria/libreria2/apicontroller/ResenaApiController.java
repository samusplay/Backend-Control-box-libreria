package com.libreria.libreria2.apicontroller;

import com.libreria.libreria2.model.CrearResenaRequest;
import com.libreria.libreria2.model.ResenaResponse;
import com.libreria.libreria2.service.ResenaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ResenaApiController implements ResenaService {
    private final ResenaService resenaService;

    @Override
    public ResenaResponse crear(CrearResenaRequest request) {
        return  resenaService.crear(request);
    }

    @Override
    public List<ResenaResponse> listarPorLibro(Long libroId) {
        return resenaService.listarPorLibro(libroId);
    }

    @Override
    public List<ResenaResponse> listarPorUsuario(Long usuarioId) {
        return  resenaService.listarPorUsuario(usuarioId);
    }
}
