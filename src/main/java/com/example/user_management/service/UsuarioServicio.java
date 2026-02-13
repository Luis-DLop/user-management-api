package com.example.user_management.service;

import com.example.user_management.dto.UsuarioResponseDTO;
import com.example.user_management.entity.Usuario;
import java.util.List;
import java.util.Optional;

public interface UsuarioServicio {
    UsuarioResponseDTO crearUsuario(Usuario usuario);

    List<UsuarioResponseDTO> getAllUsuarios();

    Optional<UsuarioResponseDTO> getUsuarioById(Long id);

    void deleteUsuario(Long id);
}
