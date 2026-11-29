package com.lira.grupo.api.lira_api.responseDto;

import com.lira.grupo.api.lira_api.entity.Aluno;
import jakarta.persistence.*;

public class SuporteResponseDto {

    private Integer idSuporte;
    private String nivel;
    private Long descricao;
    private String tipo;
    private AlunoResponseDto fkAluno;


    public SuporteResponseDto() {
    }


    public SuporteResponseDto(Integer idSuporte, String nivel, Long descricao, String tipo, AlunoResponseDto fkAluno) {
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

    public Long getDescricao() {
        return descricao;
    }

    public void setDescricao(Long descricao) {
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
