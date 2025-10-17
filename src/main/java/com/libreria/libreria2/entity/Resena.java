package com.libreria.libreria2.entity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "resena")
@Data
@NoArgsConstructor
public class Resena {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "usuario_id",nullable = false)
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "libro_id",nullable = false)
    private Libro libro;

    @Column(name = "clasificacion",nullable = false)
    private Integer calificacion;

    @Column(name = "comentario",columnDefinition = "text")
    private String comentario;

    @Column(name = "fecha_creacion",updatable = false,insertable = false)
    private LocalDateTime fechaCreacion;
}
