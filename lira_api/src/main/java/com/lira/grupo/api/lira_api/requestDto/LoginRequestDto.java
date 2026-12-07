package com.lira.grupo.api.lira_api.requestDto;

import com.lira.grupo.api.lira_api.config.security.Perfil;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class LoginRequestDto {

    @NotBlank(message = "O e-mail é obrigatório.")
    @Email(message = "O e-mail informado é inválido.")
    @Schema(description = "Email do usuário", example = "superKentClark@Lira.com")
    private String email;

    @NotBlank(message = "A senha é obrigatória.")
    @Schema(description = "Senha do usuário", example = "0culos&Capa")
    private String senha;

    @Schema(
            description = "Opcional. Tipo de usuário (ALUNO, PROFESSOR ou ADMIN). "
                    + "Se não for informado, o e-mail é procurado em alunos, depois professores, depois admins.",
            example = "ALUNO"
    )
    private Perfil perfil;

    public LoginRequestDto() {}

    public LoginRequestDto(String email, String senha) {
        this.email = email;
        this.senha = senha;
    }

    public LoginRequestDto(String email, String senha, Perfil perfil) {
        this.email = email;
        this.senha = senha;
        this.perfil = perfil;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public Perfil getPerfil() {
        return perfil;
    }

    public void setPerfil(Perfil perfil) {
        this.perfil = perfil;
    }
}
