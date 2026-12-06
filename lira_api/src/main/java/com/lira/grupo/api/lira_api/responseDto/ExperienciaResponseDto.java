package com.lira.grupo.api.lira_api.responseDto;

import com.lira.grupo.api.lira_api.entity.Professor;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

import java.time.LocalDate;

@Schema(description = "Representa os dados retornados pela API relacionado à experiência")
public class ExperienciaResponseDto {

    @Schema(
            description = "Identificador da experiência",
            examples = "1"
    )
    private Integer idExperiencia;

    @Schema(
            description = "Descrição da experiência do professor",
            examples = "Professor de violão em escola de música"
    )
    private String experiencia;

    @Schema(
            description = "Data de início da experiência, no formato AAAA-MM-DD",
            examples = "2018-03-01"
    )
    private LocalDate inicioEm;

    @Schema(
            description = "Data de término da experiência, no formato AAAA-MM-DD",
            examples = "2023-06-30"
    )
    private LocalDate terminoEm;

    @Schema(
            description = "Professor vinculado à experiência",
            implementation = ProfessorResponseDto.class
    )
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
