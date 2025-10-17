package com.libreria.libreria2.repository;

import com.libreria.libreria2.entity.Resena;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResenaRepository extends JpaRepository<Resena,Long> {

    List<Resena>findByLibro_IdOrderByFechaCreacionDesc(Long libroId);

    List<Resena>findByUsuario_IdOrderByFechaCreacionDesc(Long usuarioId);
    boolean existsByUsuario_IdAndLibro_Id(Long usuarioId,Long libroId);
}
