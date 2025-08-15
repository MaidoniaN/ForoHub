package com.aluracursos.forohub.service;

import com.aluracursos.forohub.dto.AuthResponse;
import com.aluracursos.forohub.dto.LoginRequest;
import com.aluracursos.forohub.repository.UsuarioRepository;
import com.aluracursos.forohub.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.username(),
                        request.password()
                )
        );

        var usuario = usuarioRepository.findByUsername(request.username())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        var token = jwtService.generateToken(usuario);
        return new AuthResponse(token);
    }
}