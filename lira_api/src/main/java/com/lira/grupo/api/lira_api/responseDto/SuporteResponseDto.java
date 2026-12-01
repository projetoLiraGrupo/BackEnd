package com.lira.grupo.api.lira_api.responseDto;

import com.lira.grupo.api.lira_api.entity.Aluno;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

@Schema(description = "Representa os dados retornados pela API relacionado ao suporte")
public class SuporteResponseDto {

    @Schema(
            description = "Identificador do suporte",
            examples = "1"
    )
    private Integer idSuporte;

    @Schema(
            description = "Nível do suporte",
            examples = "Alto"
    )
    private String nivel;

    @Schema(
            description = "Descrição do suporte",
            examples = "Aluno com dificuldade de acompanhar as aulas"
    )
    private String descricao;

    @Schema(
            description = "Tipo do suporte",
            examples = "Pedagógico"
    )
    private String tipo;

    @Schema(description = "Aluno vinculado ao suporte")
    private AlunoResponseDto fkAluno;


    public SuporteResponseDto() {
    }


    public SuporteResponseDto(Integer idSuporte, String nivel, String descricao, String tipo, AlunoResponseDto fkAluno) {
        this.idSuporte = idSuporte;
        this.nivel = nivel;
        this.descricao = descricao;
        this.tipo = tipo;
        this.fkAluno = fkAluno;
    }

    public Integer getIdSuporte() {
        return idSuporte;
    }

    public void setIdSuporte(Integer idSuporte) {
        this.idSuporte = idSuporte;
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

    public AlunoResponseDto getFkAluno() {
        return fkAluno;
    }

    public void setFkAluno(AlunoResponseDto fkAluno) {
        this.fkAluno = fkAluno;
    }
}
