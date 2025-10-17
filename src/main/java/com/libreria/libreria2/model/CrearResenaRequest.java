package com.libreria.libreria2.model;

import jakarta.validation.constraints.*;
import lombok.Data;


@Data
public class CrearResenaRequest {
    @NotNull(message = "El id del libro es obligatorio")
    private Long libroid;

    @NotNull(message = "El id del usuario es obligatorio")
    private Long usuarioId;
    //Luego Tomaremos el Token

   @NotNull @Min(1) @Max(5)
    private Integer calificacion;

   @Size(max=5000,message = "El comentario es muy largo")
    private String comentario;
}
