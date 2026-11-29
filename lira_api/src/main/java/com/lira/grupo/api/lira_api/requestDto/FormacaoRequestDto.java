package com.lira.grupo.api.lira_api.requestDto;

import com.lira.grupo.api.lira_api.entity.Professor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class FormacaoRequestDto {

    @NotBlank
    private String curso;

    @NotBlank
    private String instituicao;

    @NotBlank
    private String grau;

    @NotBlank
    private String status;

    @NotNull
    private LocalDate dtTermino;

    @NotNull
    private Professor fkProfessor;


    public FormacaoRequestDto() {
    }


    public FormacaoRequestDto(String curso, String instituicao, String grau, String status, LocalDate dtTermino, Professor fkProfessor) {
        this.curso = curso;
        this.instituicao = instituicao;
        this.grau = grau;
        this.status = status;
        this.dtTermino = dtTermino;
        this.fkProfessor = fkProfessor;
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
