package com.lira.grupo.api.lira_api.service;

import com.lira.grupo.api.lira_api.config.security.TokenService;
import com.lira.grupo.api.lira_api.config.security.UsuarioAutenticavel;
import com.lira.grupo.api.lira_api.requestDto.LoginRequestDto;
import com.lira.grupo.api.lira_api.responseDto.LoginResponseDto;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class LoginService {

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;

    public LoginService(AuthenticationManager authenticationManager, TokenService tokenService) {
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
    }

    /**
     * Autentica aluno, professor ou admin pelo e-mail e senha.
     *
     * <p>Se {@code request.perfil} vier preenchido, só aquele perfil é testado.
     * Caso contrário, vale o primeiro perfil (ALUNO, PROFESSOR, ADMIN) em que o
     * e-mail existe e a senha confere. Credenciais erradas geram
     * {@code BadCredentialsException}, que vira 401 no {@code GlobalExceptionHandler}.</p>
     */
    public LoginResponseDto autenticar(LoginRequestDto request) {
        UsernamePasswordAuthenticationToken credenciais = new UsernamePasswordAuthenticationToken(
                request.getEmail().trim().toLowerCase(Locale.ROOT),
                request.getSenha()
        );

        if (request.getPerfil() != null) {
            credenciais.setDetails(request.getPerfil());
        }

        Authentication authentication = authenticationManager.authenticate(credenciais);

        UsuarioAutenticavel usuario = (UsuarioAutenticavel) authentication.getPrincipal();
        String token = tokenService.gerarToken(usuario);

        return LoginResponseDto.from(usuario, token);
    }
}
