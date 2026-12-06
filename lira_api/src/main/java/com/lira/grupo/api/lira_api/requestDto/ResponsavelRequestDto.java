package com.lira.grupo.api.lira_api.requestDto;

import com.lira.grupo.api.lira_api.entity.Endereco;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Dados para cadastrar ou atualizar um responsável")
public class ResponsavelRequestDto {

    @Schema(
            description = "Nome do responsável",
            examples = "Maria da Silva"
    )
    @NotBlank
    private String nome;

    @Schema(
            description = "Telefone de contato do responsável",
            examples = "11912345678"
    )
    @NotBlank
    private String telefone;

    @Schema(
            description = "Identificador de um endereço já cadastrado, ao qual o responsável será vinculado",
            examples = "1"
    )
    @NotNull
    @Min(0)
    private Integer fkEndereco;


    public ResponsavelRequestDto() {
    }

    public ResponsavelRequestDto(String nome, String telefone, Integer fkEndereco) {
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

    public Integer getFkEndereco() {
        return fkEndereco;
    }

    public void setFkEndereco(Integer fkEndereco) {
        this.fkEndereco = fkEndereco;
    }
}
