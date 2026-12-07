package com.lira.grupo.api.lira_api.config.security;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

/**
 * Contrato comum a todos os usuários que fazem login (Aluno, Professor e Admin).
 *
 * <p>O e-mail é o {@link #getUsername()} e a senha (BCrypt) é o {@link #getPassword()}.
 * Cada usuário recebe uma única role, derivada do seu {@link Perfil}.</p>
 */
public interface UsuarioAutenticavel extends UserDetails {

    Integer getIdUsuario();

    String getNomeUsuario();

    Perfil getPerfil();

    @Override
    default Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(getPerfil().getRole()));
    }
}
