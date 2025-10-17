package com.libreria.libreria2.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="libro")
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 250,nullable = false)
    private String titulo;

    @Column(length = 200,nullable = false)
    private String autor;

    @Column(columnDefinition = "text")
    private String resumen;

     @Column(name = "fecha_publicacion")
    private LocalDate fechaPublicacion;

     @Column(name = "categoria_id")
    //Luego implmentamos la relacion
    private Integer categoria_id;
}
