package com.libreria.libreria2.model;

import com.libreria.libreria2.entity.Rol;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioResponse {

    private long id;
    private String nombre;
    private  String email;
    private Rol rol;
    private LocalDateTime fechaRegistro;
    private String fotoPerfil;
}
