package com.bienestar.notificaciones.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class DemoController {

    @GetMapping("/api/protegido")
    public String recursoProtegido() {
        return "✅ Acceso concedido al recurso protegido";
    }

    @GetMapping("/api/admin/solo-admin")
    public String adminEndpoint() {
        return "👑 Solo accesible por usuarios con rol ADMIN";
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
