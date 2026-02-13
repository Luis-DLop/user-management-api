package com.example.user_management.controller;

import com.example.user_management.dto.UsuarioDTO;
import com.example.user_management.dto.UsuarioResponseDTO;
import com.example.user_management.entity.Usuario;
import com.example.user_management.service.UsuarioServicio;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class ControlUsuario {
    private final UsuarioServicio usuarioServicio;

     public ControlUsuario(UsuarioServicio usuarioServicio){
         this.usuarioServicio = usuarioServicio;
     }

    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> crearUsuario(
            @Valid @RequestBody UsuarioDTO usuarioDTO) {

        Usuario usuario = new Usuario(
                usuarioDTO.getNombre(),
                usuarioDTO.getEmail(),
                usuarioDTO.getPassword()
        );

        return ResponseEntity.status(201)
                .body(usuarioServicio.crearUsuario(usuario));
    }

    @GetMapping
    public ResponseEntity<List<UsuarioResponseDTO>> getAllUsuarios() {
        return ResponseEntity.ok(usuarioServicio.getAllUsuarios());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> getUsuarioById(@PathVariable Long id) {
        return usuarioServicio.getUsuarioById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUsuario(@PathVariable Long id) {
        usuarioServicio.deleteUsuario(id);
        return ResponseEntity.noContent().build();
    }
}
