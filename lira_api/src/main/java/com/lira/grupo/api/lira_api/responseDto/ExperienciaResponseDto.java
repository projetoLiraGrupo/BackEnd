package com.lira.grupo.api.lira_api.responseDto;

import com.lira.grupo.api.lira_api.entity.Professor;
import jakarta.persistence.*;

import java.time.LocalDate;

public class ExperienciaResponseDto {

    private Integer idExperiencia;
    private String experiencia;
    private LocalDate inicioEm;
    private LocalDate terminoEm;
    private Professor fkProfessor;


    public ExperienciaResponseDto() {
    }


    public ExperienciaResponseDto(Integer idExperiencia, String experiencia, LocalDate inicioEm, LocalDate terminoEm, Professor fkProfessor) {
        this.idExperiencia = idExperiencia;
        this.experiencia = experiencia;
        this.inicioEm = inicioEm;
        this.terminoEm = terminoEm;
        this.fkProfessor = fkProfessor;
    }

    public Integer getIdExperiencia() {
        return idExperiencia;
    }

    public void setIdExperiencia(Integer idExperiencia) {
        this.idExperiencia = idExperiencia;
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
