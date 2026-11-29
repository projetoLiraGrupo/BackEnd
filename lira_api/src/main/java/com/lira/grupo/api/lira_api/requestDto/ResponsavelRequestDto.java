package com.lira.grupo.api.lira_api.requestDto;

import com.lira.grupo.api.lira_api.entity.Endereco;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ResponsavelRequestDto {

    @NotBlank
    private String nome;

    @NotBlank
    private String telefone;

    @NotNull
    private Endereco fkEndereco;


    public ResponsavelRequestDto() {
    }


    public ResponsavelRequestDto(String nome, String telefone, Endereco fkEndereco) {
        this.nome = nome;
        this.telefone = telefone;
        this.fkEndereco = fkEndereco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public Endereco getFkEndereco() {
        return fkEndereco;
    }

    public void setFkEndereco(Endereco fkEndereco) {
        this.fkEndereco = fkEndereco;
    }
}
