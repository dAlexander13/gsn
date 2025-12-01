package com.bienestar.notificaciones.service;

import com.bienestar.notificaciones.dto.LoginRequest;
import com.bienestar.notificaciones.dto.LoginResponse;
//import com.bienestar.notificaciones.dto.RegisterRequest;
import com.bienestar.notificaciones.dto.RegisterRequest;
import com.bienestar.notificaciones.entity.usuarioEntity;
import com.bienestar.notificaciones.repository.usuarioRepository;
import com.bienestar.notificaciones.security.JwtTokenUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class AuthService {

    private final usuarioRepository userRepository;
    private final JwtTokenUtil jwtTokenUtil;
    private final PasswordEncoder passwordEncoder;

    public AuthService(usuarioRepository userRepository, JwtTokenUtil jwtTokenUtil, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.jwtTokenUtil = jwtTokenUtil;
        this.passwordEncoder = passwordEncoder;
    }

    public LoginResponse login(LoginRequest request) {
        usuarioEntity user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Contraseña incorrecta");
        }

        String token = jwtTokenUtil.generateToken(request.getUsername());

       // LoginResponse LoginResponse = new LoginResponse(token);
        //LoginResponse.setToken(token);
        return new LoginResponse(token);
       // return token;
    }

    public String register(RegisterRequest request) {
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("El usuario ya existe");
        }

        usuarioEntity user = usuarioEntity.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .rol(request.getRol() == null ? "USER" : request.getRol())
                .build();

        userRepository.save(user);
        return "Usuario registrado correctamente";
    }
}