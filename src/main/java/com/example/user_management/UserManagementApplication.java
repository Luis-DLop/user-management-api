package com.example.user_management;

import com.example.user_management.service.UsuarioServicio;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.example.user_management.entity.Usuario;
import com.example.user_management.repository.IUsuarioRepositorio;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class UserManagementApplication {
//    @Bean
//    CommandLineRunner testService(UsuarioServicio usuarioServicio) {
//        return args -> {
//            Usuario usuario = new Usuario("Ana López", "ana@email.com", "password");
//            usuarioServicio.crearUsuario(usuario);
//
//            usuarioServicio.getAllUsuarios()
//                    .forEach(u -> System.out.println(u.getNombre()));
//        };
//    }

	public static void main(String[] args) {
		SpringApplication.run(UserManagementApplication.class, args);
	}

}
