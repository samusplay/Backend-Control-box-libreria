package com.libreria.libreria2.service.impl;

import com.libreria.libreria2.entity.Libro;
import com.libreria.libreria2.entity.Resena;
import com.libreria.libreria2.entity.Usuario;
import com.libreria.libreria2.model.CrearResenaRequest;
import com.libreria.libreria2.model.ResenaResponse;
import com.libreria.libreria2.repository.LibroRepository;
import com.libreria.libreria2.repository.ResenaRepository;
import com.libreria.libreria2.repository.UsuarioRepository;
import com.libreria.libreria2.service.ResenaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ResenaServiceImpl implements ResenaService {

    private final ResenaRepository resenaRepository;
    private final UsuarioRepository usuarioRepository;
    private final LibroRepository libroRepository;

    @Override
    public ResenaResponse crear(CrearResenaRequest request) {
        //validaciones
        Usuario usuario=usuarioRepository.findById(request.getUsuarioId())
                .orElseThrow(()->new RuntimeException("Usuario no Econtrado"));
        Libro libro=libroRepository.findById(request.getLibroid())
                .orElseThrow(()->new RuntimeException("Libro no Econtrado"));

        //Mapear Reseña
        Resena r=new Resena();
        r.setUsuario(usuario);
        r.setLibro(libro);
        r.setCalificacion(request.getCalificacion());
        r.setComentario(request.getComentario());

        //Guardar en la base de datos
        Resena guardada=resenaRepository.save(r);
        return map(guardada);
    }

    @Override
    public List<ResenaResponse> listarPorLibro(Long libroId) {
        //Retornamos las Reseñas Por libros mas recientes
        return resenaRepository.findByLibro_IdOrderByFechaCreacionDesc(libroId)
                .stream().map(this::map).toList();
    }

    @Override
    public List<ResenaResponse> listarPorUsuario(Long usuarioId) {
        //Listamos Reseñas mas recientes
        return resenaRepository.findByUsuario_IdOrderByFechaCreacionDesc(usuarioId)
                .stream().map(this::map).toList();
    }

    //Metodo privado
    private ResenaResponse map(Resena r) {
        return new ResenaResponse(
                r.getId(),
                r.getLibro().getTitulo(),
                r.getUsuario().getNombre(),
                r.getCalificacion(),
                r.getComentario(),
                r.getFechaCreacion()
        );
    }

}
