package com.lira.grupo.api.lira_api.config.security;

import com.fasterxml.jackson.annotation.JsonCreator;

import java.util.Locale;

/**
 * Tipos de usuário que podem fazer login na API.
 *
 * <p>A ordem das constantes é a ordem em que o login procura o e-mail quando
 * a requisição não informa o perfil (do menor para o maior privilégio).</p>
 */
public enum Perfil {
    ALUNO,
    PROFESSOR,
    ADMIN;

    /**
     * Nome da role usada pelo Spring Security, ex.: {@code ROLE_ADMIN}.
     * Permite usar {@code hasRole("ADMIN")} nas regras de autorização.
     */
    public String getRole() {
        return "ROLE_" + name();
    }

    /**
     * Aceita o perfil no JSON sem diferenciar maiúsculas de minúsculas
     * ("aluno", "Aluno" ou "ALUNO"). Valor vazio equivale a não informar o perfil.
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static Perfil from(String valor) {
        if (valor == null || valor.isBlank()) {
            return null;
        }
        return Perfil.valueOf(valor.trim().toUpperCase(Locale.ROOT));
    }
}
