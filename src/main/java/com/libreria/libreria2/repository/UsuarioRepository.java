package com.libreria.libreria2.repository;

import com.libreria.libreria2.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario,Long> {
    //Consultas para halla el email y validar que exista
    Optional<Usuario>findByEmail(String email);
    boolean existsByEmail(String email);
}
