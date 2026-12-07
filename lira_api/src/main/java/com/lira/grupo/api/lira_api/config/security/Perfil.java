package com.lira.grupo.api.lira_api.config.security;

import com.fasterxml.jackson.annotation.JsonCreator;

import java.util.Locale;


public enum Perfil {
    ALUNO,
    PROFESSOR,
    ADMIN;


    public String getRole() {
        return "ROLE_" + name();
    }

    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static Perfil from(String valor) {
        if (valor == null || valor.isBlank()) {
            return null;
        }
        return Perfil.valueOf(valor.trim().toUpperCase(Locale.ROOT));
    }
}
