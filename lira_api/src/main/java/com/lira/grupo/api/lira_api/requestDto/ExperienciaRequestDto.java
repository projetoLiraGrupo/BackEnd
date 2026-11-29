package com.lira.grupo.api.lira_api.requestDto;

import com.lira.grupo.api.lira_api.entity.Professor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class ExperienciaRequestDto {

    @NotBlank
    private String experiencia;

    @NotNull
    private LocalDate inicioEm;

    @NotNull
    private LocalDate terminoEm;

    @NotNull
    private Professor fkProfessor;


    public ExperienciaRequestDto() {
    }


    public ExperienciaRequestDto(String experiencia, LocalDate inicioEm, LocalDate terminoEm, Professor fkProfessor) {
        this.experiencia = experiencia;
        this.inicioEm = inicioEm;
        this.terminoEm = terminoEm;
        this.fkProfessor = fkProfessor;
    }

    public String getExperiencia() {
        return experiencia;
    }

    public void setExperiencia(String experiencia) {
        this.experiencia = experiencia;
    }

    public LocalDate getInicioEm() {
        return inicioEm;
    }

    public void setInicioEm(LocalDate inicioEm) {
        this.inicioEm = inicioEm;
    }

    public LocalDate getTerminoEm() {
        return terminoEm;
    }

    public void setTerminoEm(LocalDate terminoEm) {
        this.terminoEm = terminoEm;
    }

    public Professor getFkProfessor() {
        return fkProfessor;
    }

    public void setFkProfessor(Professor fkProfessor) {
        this.fkProfessor = fkProfessor;
    }
}
