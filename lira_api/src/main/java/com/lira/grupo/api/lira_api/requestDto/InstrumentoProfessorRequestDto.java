package com.lira.grupo.api.lira_api.requestDto;

import com.lira.grupo.api.lira_api.entity.Aluno;
import com.lira.grupo.api.lira_api.entity.Instrumento;
import com.lira.grupo.api.lira_api.entity.Professor;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class InstrumentoProfessorRequestDto {
    @NotNull
    @Min(0)
    private Integer fkProfessor;
    @NotNull
    @Min(0)
    private Integer fkInstrumento;

    public InstrumentoProfessorRequestDto() {
    }

    public InstrumentoProfessorRequestDto(Integer fkProfessor, Integer fkInstrumento) {
        this.fkProfessor = fkProfessor;
        this.fkInstrumento = fkInstrumento;
    }

    public Integer getFkProfessor() {
        return fkProfessor;
    }

    public void setFkProfessor(Integer fkProfessor) {
        this.fkProfessor = fkProfessor;
    }

    public Integer getFkInstrumento() {
        return fkInstrumento;
    }

    public void setFkInstrumento(Integer fkInstrumento) {
        this.fkInstrumento = fkInstrumento;
    }
}
