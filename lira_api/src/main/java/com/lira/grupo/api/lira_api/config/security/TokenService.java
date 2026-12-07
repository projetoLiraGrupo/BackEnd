package com.lira.grupo.api.lira_api.config.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

@Service
public class TokenService {

    private static final String ISSUER = "lira-api";
    private static final String CLAIM_PERFIL = "perfil";
    private static final String CLAIM_ID = "id";
    private static final String CLAIM_AUTHORITIES = "authorities";

    private final String secret;
    private final long expirationSeconds;

    public TokenService(
            @Value("${api.security.token.secret:}") String secret,
            @Value("${api.security.token.expiration-seconds:3600}") long expirationSeconds,
            @Value("${spring.application.name:}") String nomeAplicacao
    ) {
        if (secret == null || secret.isBlank()) {
            throw new IllegalStateException(mensagemSemSegredo(nomeAplicacao));
        }
        this.secret = secret;
        this.expirationSeconds = expirationSeconds;
    }

    /** Explica por que o segredo não chegou: application.properties não carregado, .env ausente ou vazio. */
    private static String mensagemSemSegredo(String nomeAplicacao) {
        Path env = Path.of(System.getProperty("user.dir"), ".env").toAbsolutePath().normalize();
        StringBuilder msg = new StringBuilder("JWT_SECRET não definido; a aplicação precisa dele para assinar os logins.");
        if (nomeAplicacao == null || nomeAplicacao.isBlank()) {
            msg.append(" O application.properties não foi carregado (ou está desatualizado): confira")
                    .append(" src/main/resources/application.properties e recompile o projeto (na IDE: Build > Rebuild Project).");
        } else if (!Files.exists(env)) {
            msg.append(" O arquivo .env não foi encontrado em ").append(env)
                    .append(". Crie-o a partir do .env.example na pasta do pom.xml e rode o backend a partir dela")
                    .append(" (na IDE: Run Configuration > Working directory = pasta do lira_api).");
        } else {
            msg.append(" O arquivo ").append(env).append(" foi lido, mas não tem JWT_SECRET preenchido")
                    .append(" (formato: JWT_SECRET=valor, sem aspas e sem \"export\").");
        }
        msg.append(" Também é possível definir a variável de ambiente JWT_SECRET.");
        return msg.toString();
    }

    /**
     * Dados confiáveis extraídos de um token válido: quem é o usuário e em qual
     * tabela procurá-lo (o mesmo e-mail pode existir em perfis diferentes).
     */
    public record DadosToken(String email, Perfil perfil) {
    }

    public String gerarToken(UsuarioAutenticavel usuario) {
        try {
            Instant agora = Instant.now();

            List<String> authorities = usuario.getAuthorities()
                    .stream()
                    .map(GrantedAuthority::getAuthority)
                    .toList();

            return JWT.create()
                    .withIssuer(ISSUER)
                    .withSubject(usuario.getUsername())
                    .withClaim(CLAIM_PERFIL, usuario.getPerfil().name())
                    .withClaim(CLAIM_ID, usuario.getIdUsuario())
                    .withClaim(CLAIM_AUTHORITIES, authorities)
                    .withIssuedAt(agora)
                    .withExpiresAt(agora.plus(expirationSeconds, ChronoUnit.SECONDS))
                    .sign(algorithm());

        } catch (JWTCreationException exception) {
            throw new IllegalStateException("Não foi possível gerar o token de autenticação.", exception);
        }
    }

    /**
     * Valida assinatura, emissor e expiração. Tokens sem perfil (gerados antes
     * do login de professor/admin) são recusados: basta fazer login de novo.
     */
    public Optional<DadosToken> validarToken(String token) {
        if (token == null || token.isBlank()) {
            return Optional.empty();
        }

        try {
            DecodedJWT jwt = JWT.require(algorithm())
                    .withIssuer(ISSUER)
                    .build()
                    .verify(token);

            String email = jwt.getSubject();
            String perfil = jwt.getClaim(CLAIM_PERFIL).asString();

            if (email == null || email.isBlank() || perfil == null) {
                return Optional.empty();
            }

            return Optional.of(new DadosToken(email, Perfil.valueOf(perfil)));

        } catch (JWTVerificationException | IllegalArgumentException exception) {
            return Optional.empty();
        }
    }

    private Algorithm algorithm() {
        return Algorithm.HMAC256(secret);
    }
}
