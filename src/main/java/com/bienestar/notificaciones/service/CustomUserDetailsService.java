package com.bienestar.notificaciones.service;
import com.bienestar.notificaciones.entity.usuarioEntity;
import com.bienestar.notificaciones.repository.usuarioRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final usuarioRepository userRepository;
    public CustomUserDetailsService(usuarioRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        usuarioEntity user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));

        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getUsername())
                .password(user.getPassword())
                .roles(user.getRol()) // Ejemplo: "USER" o "ADMIN"
                .build();
    }
}
