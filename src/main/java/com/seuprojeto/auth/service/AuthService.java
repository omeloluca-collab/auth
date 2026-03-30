package com.seuprojeto.auth.service;

import com.seuprojeto.auth.dto.LoginRequest;
import com.seuprojeto.auth.entity.Usuario;
import com.seuprojeto.auth.exception.SenhaInvalidaException;
import com.seuprojeto.auth.exception.UsuarioNaoEncontradoException;
import com.seuprojeto.auth.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Usuario autenticar(LoginRequest request) {
        Usuario usuario = usuarioRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new UsuarioNaoEncontradoException("Usuário não existe"));

        if (!passwordEncoder.matches(request.getPassword(), usuario.getSenha())) {
            throw new SenhaInvalidaException("Senha está errada");
        }

        return usuario;
    }
}
