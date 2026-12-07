package com.lira.grupo.api.lira_api.responseDto;

import com.lira.grupo.api.lira_api.config.security.Perfil;
import com.lira.grupo.api.lira_api.config.security.UsuarioAutenticavel;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dados retornados após um login bem-sucedido (aluno, professor ou admin)")
public class LoginResponseDto {

    @Schema(description = "Identificador do usuário na tabela do seu perfil (idAluno, idProfessor ou idAdmin)", example = "1")
    private Integer id;

    @Schema(description = "Nome do usuário", example = "Clark Kent")
    private String nome;

    @Schema(description = "Email do usuário", example = "superkentclark@lira.com")
    private String email;

    @Schema(description = "Tipo de usuário autenticado", example = "ALUNO")
    private Perfil perfil;

    @Schema(description = "Token JWT. Também é enviado no cookie httpOnly 'authToken'.",
            example = "eyJhbGciOiJIUzI1NiJ9...")
    private String token;

    public LoginResponseDto() {
    }

    public static LoginResponseDto from(UsuarioAutenticavel usuario, String token) {
        LoginResponseDto dto = new LoginResponseDto();
        dto.id = usuario.getIdUsuario();
        dto.nome = usuario.getNomeUsuario();
        dto.email = usuario.getUsername();
        dto.perfil = usuario.getPerfil();
        dto.token = token;
        return dto;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Perfil getPerfil() {
        return perfil;
    }

    public void setPerfil(Perfil perfil) {
        this.perfil = perfil;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
