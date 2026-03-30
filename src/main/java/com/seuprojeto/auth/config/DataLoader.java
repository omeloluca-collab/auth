package com.seuprojeto.auth.config;

import com.seuprojeto.auth.entity.Usuario;
import com.seuprojeto.auth.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataLoader {

    @Bean
    public CommandLineRunner initDatabase(UsuarioRepository usuarioRepository,
                                          PasswordEncoder passwordEncoder) {
        return args -> {
            if (usuarioRepository.findByUsername("admin").isEmpty()) {
                Usuario usuario = new Usuario();
                usuario.setUsername("admin");
                usuario.setSenha(passwordEncoder.encode("123456"));
                usuario.setRole("ROLE_USER");
                usuarioRepository.save(usuario);
            }
        };
    }
}
