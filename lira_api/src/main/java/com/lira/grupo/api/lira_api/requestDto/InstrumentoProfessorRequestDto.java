package com.lira.grupo.api.lira_api.requestDto;

import com.lira.grupo.api.lira_api.entity.Aluno;
import com.lira.grupo.api.lira_api.entity.Instrumento;
import com.lira.grupo.api.lira_api.entity.Professor;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Dados para vincular ou atualizar o vínculo entre instrumento e professor")
public class InstrumentoProfessorRequestDto {

    @Schema(
            description = "Identificador de um professor já cadastrado",
            examples = "1"
    )
    @NotNull
    @Min(1)
    private Integer fkProfessor;

    @Schema(
            description = "Identificador de um instrumento já cadastrado",
            examples = "1"
    )
    @NotNull
    @Min(1)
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
