package com.libreria.libreria2.service.impl;

import com.libreria.libreria2.entity.Libro;
import com.libreria.libreria2.model.LibroResponse;
import com.libreria.libreria2.repository.LibroRepository;
import com.libreria.libreria2.service.LibroService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LibroServiceImpl implements LibroService {
    private final LibroRepository libroRepository;

    @Override
    public List<LibroResponse> listar() {
        //devolvemos atravez de la consulta a Nuestro Dto
        return  libroRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }
    //Metodo para mapear mas rapido
    private LibroResponse toResponse(Libro l) {
        return new LibroResponse(
                l.getId(),
                l.getTitulo(),
                l.getAutor(),
                l.getCategoria_id(),
                l.getResumen()
        );
    }
}
