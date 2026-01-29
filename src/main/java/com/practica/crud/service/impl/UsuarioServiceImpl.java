package com.practica.crud.service.impl;

import com.practica.crud.dto.request.UsuarioRequest;
import com.practica.crud.dto.response.UsuarioResponse;
import com.practica.crud.exeption.ResourceNotFoundException;
import com.practica.crud.model.Usuario;
import com.practica.crud.repository.UsuarioRepository;
import com.practica.crud.service.UsuarioService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioServiceImpl(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UsuarioResponse crear(UsuarioRequest request) {
        Usuario usuario = new Usuario();
        usuario.setNombre(request.getNombre());
        usuario.setEmail(request.getEmail());
        usuario.setPassword(request.getPassword());

        Usuario guardado = usuarioRepository.save(usuario);

        return new UsuarioResponse(
                guardado.getId(),
                guardado.getNombre(),
                guardado.getEmail()
        );
    }

    @Override
    public List<UsuarioResponse> listar() {
        return usuarioRepository.findAll()
                .stream()
                .map(u -> new UsuarioResponse(
                        u.getId(),
                        u.getNombre(),
                        u.getEmail()
                        )).toList();
    }

    @Override
    public UsuarioResponse obtenerPorId(Long id) {
        Usuario usuario = usuarioRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Usuario no encontrado"));
        return new UsuarioResponse(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getEmail()
        );
    }

    @Override
    public UsuarioResponse actualizar(Long id, UsuarioRequest request) {
        Usuario usuario = usuarioRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Usuario no encontrado"));

        usuario.setNombre(request.getNombre());
        usuario.setEmail(request.getEmail());
        usuario.setPassword(request.getPassword());

        Usuario guardado = usuarioRepository.save(usuario);
        return new UsuarioResponse(
                guardado.getId(),
                guardado.getNombre(),
                guardado.getEmail()
        );
    }

    @Override
    public void eliminar(Long id) {
        if  (!usuarioRepository.existsById(id)){
            throw new ResourceNotFoundException("Usuario no encontrado");
        };
        usuarioRepository.deleteById(id);
    }
}
