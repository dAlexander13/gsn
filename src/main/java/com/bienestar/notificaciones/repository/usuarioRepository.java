package com.bienestar.notificaciones.repository;

import com.bienestar.notificaciones.entity.usuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface usuarioRepository extends JpaRepository<usuarioEntity, Long> {
    Optional<usuarioEntity> findByUsername(String username);
}
