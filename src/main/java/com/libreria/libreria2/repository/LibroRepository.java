package com.libreria.libreria2.repository;

import com.libreria.libreria2.entity.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

//Hacer consultas a nuestra Base de datos
public interface LibroRepository extends JpaRepository<Libro,Long> {
}
