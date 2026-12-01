package com.lira.grupo.api.lira_api.responseDto;

import com.lira.grupo.api.lira_api.entity.Professor;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

import java.time.LocalDate;

@Schema(description = "Representa os dados retornados pela API relacionado à formação")
public class FormacaoResponseDto {

    @Schema(
            description = "Identificador da formação",
            examples = "1"
    )
    private Integer idFormacao;

    @Schema(
            description = "Nome do curso",
            examples = "Música"
    )
    private String curso;

    @Schema(
            description = "Instituição onde a formação foi realizada",
            examples = "Universidade de São Paulo"
    )
    private String instituicao;

    @Schema(
            description = "Grau da formação",
            examples = "Graduação"
    )
    private String grau;

    @Schema(
            description = "Situação da formação",
            examples = "Concluído"
    )
    private String status;

    @Schema(
            description = "Data de término da formação, no formato AAAA-MM-DD",
            examples = "2024-12-15"
    )
    private LocalDate dtTermino;

    @Schema(
            description = "Professor vinculado à formação",
            implementation = ProfessorResponseDto.class
    )
    private Professor fkProfessor;


    public FormacaoResponseDto() {
    }


    public FormacaoResponseDto(Integer idFormacao, String curso, String instituicao, String grau, String status, LocalDate dtTermino, Professor fkProfessor) {
        this.idFormacao = idFormacao;
        this.curso = curso;
        this.instituicao = instituicao;
        this.grau = grau;
        this.status = status;
        this.dtTermino = dtTermino;
        this.fkProfessor = fkProfessor;
    }

    public Integer getIdFormacao() {
        return idFormacao;
    }

    public void setIdFormacao(Integer idFormacao) {
        this.idFormacao = idFormacao;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public String getInstituicao() {
        return instituicao;
    }

    public void setInstituicao(String instituicao) {
        this.instituicao = instituicao;
    }

    public String getGrau() {
        return grau;
    }

    public void setGrau(String grau) {
        this.grau = grau;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getDtTermino() {
        return dtTermino;
    }

    public void setDtTermino(LocalDate dtTermino) {
        this.dtTermino = dtTermino;
    }

    public Professor getFkProfessor() {
        return fkProfessor;
    }

    public void setFkProfessor(Professor fkProfessor) {
        this.fkProfessor = fkProfessor;
    }
}
