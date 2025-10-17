package com.libreria.libreria2.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

//Lo que pasamos Angular
@Data
@AllArgsConstructor
public class ResenaResponse {
    private Long id;
    private String libro;
    private String usuario;
    private Integer calificacion;
    private String comentario;
    private LocalDateTime fechaCreacion;
}
