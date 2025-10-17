package com.libreria.libreria2.service.impl;

import com.libreria.libreria2.entity.Usuario;
import com.libreria.libreria2.model.AuthResponse;
import com.libreria.libreria2.model.LoginRequest;
import com.libreria.libreria2.model.RegistroRequest;
import com.libreria.libreria2.model.UsuarioResponse;
import com.libreria.libreria2.repository.UsuarioRepository;
import com.libreria.libreria2.security.JwtUtil;
import com.libreria.libreria2.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {
    //Inyectamos clases para manejarlas en la Logica
    private final UsuarioRepository usuarioRepository;
    private final JwtUtil jwtUtil;
    private final BCryptPasswordEncoder passwordEncoder=new BCryptPasswordEncoder();

    @Override
    public UsuarioResponse registrar(RegistroRequest request) {
        //Validar que el correo ya esta en uso
        if(usuarioRepository.existsByEmail(request.getEmail().toLowerCase())){
            throw  new RuntimeException("El correo electronico ya esta registrado");
        }
        //Crear la entidad del usuario
        Usuario nuevoUsuario=new Usuario();
        nuevoUsuario.setNombre(request.getNombre());
        nuevoUsuario.setEmail(request.getEmail().toLowerCase());
        nuevoUsuario.setPasswordHash(passwordEncoder.encode(request.getPassword()));

        //Guardamos en la base de datos
        Usuario guardado=usuarioRepository.save(nuevoUsuario);
        //Devolvemos la Respuesta
        return mapToResponse(guardado);
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        //Buscar el Usuario por email
        Optional<Usuario>usuarioOpt=usuarioRepository.findByEmail(request.getEmail().toLowerCase());
        if(usuarioOpt.isEmpty()){
            throw  new RuntimeException("Usuario no encontrado");
        }
        Usuario usuario=usuarioOpt.get();

        //Verificar la contraseña
        if(!passwordEncoder.matches(request.getPassword(),usuario.getPasswordHash())){
            throw  new RuntimeException("Contraseña incorrecta");
        }
        // Generar Token Jwt
        String token= jwtUtil.generateToken(usuario.getEmail(),usuario.getRol());

        //Generamos el mapeo
        UsuarioResponse userResponese=new UsuarioResponse(
                //Hay que respetar el orden
                usuario.getId(),
                usuario.getNombre(),
                usuario.getEmail(),
                usuario.getRol(),
                usuario.getFechaRegistro(),
                usuario.getFotoPerfil()

        );
        return new AuthResponse("Bearer",token,3600,userResponese);


    }

    @Override
    public boolean emailDisponible(String email) {
        return !usuarioRepository.existsByEmail(email.toLowerCase());
    }

    @Override
    public UsuarioResponse obtenerPorEmail(String email) {
        Usuario usuario=usuarioRepository.findByEmail(email.toLowerCase())
                .orElseThrow(()->new RuntimeException("Usuario no encontrado"));
        return mapToResponse(usuario);
    }
    //Metodo privado para mapear la entidad al Dto de respuesta
    private UsuarioResponse mapToResponse(Usuario usuario) {
        UsuarioResponse response = new UsuarioResponse();
        response.setId(usuario.getId());
        response.setNombre(usuario.getNombre());
        response.setEmail(usuario.getEmail());
        response.setRol(usuario.getRol());
        response.setFechaRegistro(usuario.getFechaRegistro());
        response.setFotoPerfil(usuario.getFotoPerfil());
        return response;
    }
}
