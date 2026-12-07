package com.lira.grupo.api.lira_api.config.security;

import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;

/**
 * Autentica apenas usuários de um {@link Perfil}.
 *
 * <p>O {@code AuthenticationManager} tem um destes para cada perfil e tenta um
 * de cada vez. Se o login pediu um perfil específico (guardado em
 * {@link Authentication#getDetails()}), os provedores dos outros perfis
 * devolvem {@code null}, o que faz o {@code ProviderManager} passar adiante.</p>
 */
public class PerfilAuthenticationProvider implements AuthenticationProvider {

    private final Perfil perfil;
    private final AuthenticationProvider delegate;

    public PerfilAuthenticationProvider(Perfil perfil, AuthenticationProvider delegate) {
        this.perfil = perfil;
        this.delegate = delegate;
    }

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        if (authentication.getDetails() instanceof Perfil perfilSolicitado && perfilSolicitado != perfil) {
            return null;
        }
        return delegate.authenticate(authentication);
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return delegate.supports(authentication);
    }
}
