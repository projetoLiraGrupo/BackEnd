package com.lira.grupo.api.lira_api.responseDto;

import com.lira.grupo.api.lira_api.entity.Endereco;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

@Schema(description = "Representa os dados retornados pela API relacionado ao responsável")
public class ResponsavelResponseDto {

    @Schema(
            description = "Identificador do responsável",
            examples = "1"
    )
    private Integer idResponsavel;

    @Schema(
            description = "Nome do responsável",
            examples = "Maria da Silva"
    )
    private String nome;

    @Schema(
            description = "Telefone de contato do responsável",
            examples = "11912345678"
    )
    private String telefone;

    @Schema(
            description = "Endereço vinculado ao responsável",
            implementation = EnderecoResponseDto.class
    )
    private Endereco fkEndereco;

    public ResponsavelResponseDto(Integer idResponsavel, String nome, String telefone, Endereco fkEndereco) {
        this.idResponsavel = idResponsavel;
        this.nome = nome;
        this.telefone = telefone;
        this.fkEndereco = fkEndereco;
    }

    public ResponsavelResponseDto() {
    }

    public Integer getIdResponsavel() {
        return idResponsavel;
    }

    public void setIdResponsavel(Integer idResponsavel) {
        this.idResponsavel = idResponsavel;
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
