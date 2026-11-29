package com.lira.grupo.api.lira_api.responseDto;

import com.lira.grupo.api.lira_api.entity.Professor;
import jakarta.persistence.*;

import java.time.LocalDate;

public class FormacaoResponseDto {

    private Integer idFormacao;
    private String curso;
    private String instituicao;
    private String grau;
    private String status;
    private LocalDate dtTermino;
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
