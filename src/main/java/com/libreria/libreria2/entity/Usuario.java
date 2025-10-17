package com.libreria.libreria2.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "usuario")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 120,nullable = false)
    private String nombre;

    @Column(length = 190,nullable = false,unique = true)
    private String email;

    @Column(name = "password_hash",length = 225,nullable = false)
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    @Column(length = 10,nullable = false)
    private Rol rol;

    @Column(name = "fecha_registro")
    private LocalDateTime fechaRegistro;

    @Column(name = "foto_perfil",length = 255)
    private String fotoPerfil;

    @Column(name = "token_recuperacion",length = 255)
    private String tokenRecuperacion;

    @Column(name = "token_expira_en")
    private LocalDateTime tokenExpiraEn;

    //auto asignar valores
    @PrePersist
    private void prePersist(){
        if(fechaRegistro==null){
            fechaRegistro=LocalDateTime.now();
        }
        if(rol==null){
            rol=Rol.USER;
        }
        if(email !=null){
            email=email.toLowerCase();
        }
    }

}
