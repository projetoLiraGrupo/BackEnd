package com.lira.grupo.api.lira_api.requestDto;

import com.lira.grupo.api.lira_api.entity.Endereco;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
@Schema(description = "Dados para cadastrar um professor")
public class ProfessorRequestDto {
    @Schema(description = "Nome do Professor", examples = "David Luiz")
    @NotBlank(message = "O nome do professor é obrigatório.")
    private String nome;

    @Schema(description = "Email do Professor", examples = "davi@lira.prof.com")
    @NotBlank(message = "O email do professor é obrigatório.")
    @Email
    private String email;

    @Schema(description = "Senha do Professor", examples = "dfv6+40dsfv")
    @NotBlank(message = "A senha do professor é obrigatória.")
    private String senha;

    @Schema(description = "Telefone do Professor", examples = "11911111111")
    @NotBlank(message = "O telefone do professor é obrigatório.")
    private String telefone;

    @Schema(description = "Data da criação da conta do Professor", examples = "2026-10-24")
    private LocalDate criadoEm;

    @Schema(description = "Identificador do endereço do Professor", examples = "2")
    @NotNull(message = "O endereço do professor é obrigatório.")
    private Endereco fkEndereco;


    public ProfessorRequestDto() {
    }


    public ProfessorRequestDto(String nome, String email, String senha, String telefone, LocalDate criadoEm, Endereco fkEndereco) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.telefone = telefone;
        this.criadoEm = criadoEm;
        this.fkEndereco = fkEndereco;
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

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public LocalDate getCriadoEm() {
        return criadoEm;
    }

    public void setCriadoEm(LocalDate criadoEm) {
        this.criadoEm = criadoEm;
    }

    public Endereco getFkEndereco() {
        return fkEndereco;
    }

    public void setFkEndereco(Endereco fkEndereco) {
        this.fkEndereco = fkEndereco;
    }
}
