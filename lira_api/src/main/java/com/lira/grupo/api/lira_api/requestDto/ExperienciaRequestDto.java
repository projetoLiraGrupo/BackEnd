package com.lira.grupo.api.lira_api.requestDto;

import com.lira.grupo.api.lira_api.entity.Professor;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

@Schema(description = "Dados para cadastrar ou atualizar uma experiência")
public class ExperienciaRequestDto {

    @Schema(
            description = "Descrição da experiência do professor",
            examples = "Professor de violão em escola de música"
    )
    @NotBlank
    private String experiencia;

    @Schema(
            description = "Data de início da experiência, no formato AAAA-MM-DD",
            examples = "2018-03-01"
    )
    @NotNull
    private LocalDate inicioEm;

    @Schema(
            description = "Data de término da experiência, no formato AAAA-MM-DD",
            examples = "2023-06-30"
    )
    @NotNull
    private LocalDate terminoEm;

    @Schema(
            description = "Identificador de um professor já cadastrado, ao qual a experiência será vinculada",
            examples = "1"
    )
    @NotNull
    @Min(0)
    private Integer fkProfessor;


    public ExperienciaRequestDto() {
    }


    public ExperienciaRequestDto(String experiencia, LocalDate inicioEm, LocalDate terminoEm, Integer fkProfessor) {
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

    public Integer getFkProfessor() {
        return fkProfessor;
    }

    public void setFkProfessor(Integer fkProfessor) {
        this.fkProfessor = fkProfessor;
    }
}
