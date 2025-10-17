package com.libreria.libreria2.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//lo que vamos pasar Angular
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LibroResponse {
    private Long id;
    private String titulo;
    private String autor;
    private Integer categoriaId;
    private String resumen;
}
