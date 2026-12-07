package com.lira.grupo.api.lira_api.controller;

import com.lira.grupo.api.lira_api.config.security.SecurityFilter;
import com.lira.grupo.api.lira_api.config.security.UsuarioAutenticavel;
import com.lira.grupo.api.lira_api.requestDto.LoginRequestDto;
import com.lira.grupo.api.lira_api.responseDto.LoginResponseDto;
import com.lira.grupo.api.lira_api.service.LoginService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.time.Duration;

@Tag(name = "Autenticação", description = "Login e logout de alunos, professores e administradores")
@RestController
@RequestMapping("/auth")
public class LoginController {

    private final LoginService loginService;
    private final boolean secureCookie;
    private final long expirationSeconds;

    public LoginController(
            LoginService loginService,
            @Value("${api.security.cookie.secure:false}") boolean secureCookie,
            @Value("${api.security.token.expiration-seconds:3600}") long expirationSeconds
    ) {
        this.loginService = loginService;
        this.secureCookie = secureCookie;
        this.expirationSeconds = expirationSeconds;
    }

    @Operation(
            summary = "Faz login",
            description = "Autentica um aluno, professor ou admin. Devolve o token JWT no corpo e no cookie "
                    + "httpOnly 'authToken'. O campo 'perfil' é opcional: sem ele, o e-mail é procurado em "
                    + "alunos, depois professores, depois admins. Credenciais inválidas retornam 401."
    )
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(
            @Valid @RequestBody LoginRequestDto request,
            HttpServletResponse response
    ) {
        LoginResponseDto autenticado = loginService.autenticar(request);

        ResponseCookie cookie = ResponseCookie.from(SecurityFilter.COOKIE_NAME, autenticado.getToken())
                .httpOnly(true)
                .secure(secureCookie)
                .sameSite("Strict")
                .path("/")
                .maxAge(Duration.ofSeconds(expirationSeconds))
                .build();

        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
        return ResponseEntity.ok(autenticado);
    }

    @Operation(
            summary = "Usuário logado",
            description = "Devolve quem está autenticado pelo token (cookie 'authToken' ou Bearer): id, nome, "
                    + "e-mail e perfil, sem o token. Sem login válido, ou se a conta não existe mais, retorna 401. "
                    + "O front usa esta rota para confirmar a sessão ao abrir a página."
    )
    @GetMapping("/me")
    public ResponseEntity<LoginResponseDto> me(@AuthenticationPrincipal UsuarioAutenticavel usuario) {
        if (usuario == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Faça login para continuar.");
        }
        return ResponseEntity.ok(LoginResponseDto.from(usuario, null));
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(HttpServletResponse response) {
        ResponseCookie cookie = ResponseCookie.from(SecurityFilter.COOKIE_NAME, "")
                .httpOnly(true)
                .secure(secureCookie)
                .sameSite("Strict")
                .path("/")
                .maxAge(Duration.ZERO)
                .build();

        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
        return ResponseEntity.noContent().build();
    }
}
