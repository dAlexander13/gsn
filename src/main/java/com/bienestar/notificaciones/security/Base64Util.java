package com.bienestar.notificaciones.security;

import java.util.Base64;

public class Base64Util {

    // 🔹 Codifica una cadena de texto a Base64
    public static String encodeToBase64(String texto) {
        return Base64.getEncoder().encodeToString(texto.getBytes());
    }

    // 🔹 Decodifica una cadena desde Base64
    public static String decodeFromBase64(String base64Texto) {
        byte[] decodedBytes = Base64.getDecoder().decode(base64Texto);
        return new String(decodedBytes);
    }
}

