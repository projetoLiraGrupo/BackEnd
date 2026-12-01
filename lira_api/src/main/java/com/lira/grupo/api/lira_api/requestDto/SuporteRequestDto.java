package com.lira.grupo.api.lira_api.requestDto;

import com.lira.grupo.api.lira_api.entity.Aluno;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Dados para cadastrar ou atualizar um suporte")
public class SuporteRequestDto {

    @Schema(
            description = "Nível do suporte",
            examples = "Alto"
    )
    @NotBlank
    private String nivel;

    @Schema(
            description = "Descrição do suporte",
            examples = "Aluno com dificuldade de acompanhar as aulas"
    )
    @NotNull
    private String descricao;

    @Schema(
            description = "Tipo do suporte",
            examples = "Pedagógico"
    )
    @NotBlank
    private String tipo;

    @Schema(
            description = "Identificador de um aluno já cadastrado, ao qual o suporte será vinculado",
            examples = "1"
    )
    @NotNull
    @Min(1)
    private Integer fkAluno;


    public SuporteRequestDto() {
    }

    public SuporteRequestDto(String nivel, String descricao, String tipo, Integer fkAluno) {
        this.nivel = nivel;
        this.descricao = descricao;
        this.tipo = tipo;
        this.fkAluno = fkAluno;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Integer getFkAluno() {
        return fkAluno;
    }

    public void setFkAluno(Integer fkAluno) {
        this.fkAluno = fkAluno;
    }
}
