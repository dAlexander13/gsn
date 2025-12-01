package com.bienestar.notificaciones.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;


@AllArgsConstructor
public class LoginResponse {
    private String token;

    //public LoginResponse() {
    //}

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
