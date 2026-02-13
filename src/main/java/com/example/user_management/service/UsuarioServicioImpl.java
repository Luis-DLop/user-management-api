package com.example.user_management.service;

import com.example.user_management.dto.UsuarioResponseDTO;
import com.example.user_management.entity.Usuario;
import com.example.user_management.repository.IUsuarioRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import com.example.user_management.repository.IUsuarioRepositorio;

@Service
public class UsuarioServicioImpl implements UsuarioServicio {

    private final IUsuarioRepositorio usuarioRepositorio;

    public UsuarioServicioImpl(IUsuarioRepositorio usuarioRepositorio){
        this.usuarioRepositorio = usuarioRepositorio;
    }

    @Override
    public UsuarioResponseDTO crearUsuario(Usuario usuario) {
        Usuario saved = usuarioRepositorio.save(usuario);
        return new UsuarioResponseDTO(
                saved.getId(),
                saved.getNombre(),
                saved.getEmail()
        );
    }

    @Override
    public List<UsuarioResponseDTO> getAllUsuarios() {
        return usuarioRepositorio.findAll()
                .stream()
                .map(u -> new UsuarioResponseDTO(
                        u.getId(),
                        u.getNombre(),
                        u.getEmail()
                ))
                .toList();
    }

    @Override
    public Optional<UsuarioResponseDTO> getUsuarioById(Long id) {
        return usuarioRepositorio.findById(id)
                .map(u -> new UsuarioResponseDTO(
                        u.getId(),
                        u.getNombre(),
                        u.getEmail()
                ));
    }

    @Override
    public void deleteUsuario(Long id) {
        usuarioRepositorio.deleteById(id);
    }
}
