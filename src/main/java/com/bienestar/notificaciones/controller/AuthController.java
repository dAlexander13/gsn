package com.bienestar.notificaciones.controller;

import com.bienestar.notificaciones.dto.LoginRequest;
import com.bienestar.notificaciones.dto.LoginResponse;
import com.bienestar.notificaciones.dto.RegisterRequest;
import com.bienestar.notificaciones.service.AuthService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @GetMapping("/profile")
    public Map<String, Object> getProfile() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        return Map.of(
                "message", "✅ Acceso concedido. Token JWT válido.",
                "usuario", authentication.getName(),
                "roles", authentication.getAuthorities()
        );
    }
}