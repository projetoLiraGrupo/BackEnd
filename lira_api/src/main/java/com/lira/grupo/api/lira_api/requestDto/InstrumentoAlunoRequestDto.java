package com.lira.grupo.api.lira_api.requestDto;

import com.lira.grupo.api.lira_api.entity.Aluno;
import com.lira.grupo.api.lira_api.entity.Instrumento;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Dados para vincular ou atualizar o vínculo entre instrumento e aluno")
public class InstrumentoAlunoRequestDto {

    @Schema(
            description = "Identificador de um instrumento já cadastrado",
            examples = "1"
    )
    @NotNull
    @Min(1)
    private Integer fkInstrumento;

    @Schema(
            description = "Identificador de um aluno já cadastrado",
            examples = "1"
    )
    @NotNull
    @Min(1)
    private Integer fkAluno;

    @Schema(
            description = "Nível do aluno no instrumento",
            examples = "Iniciante"
    )
    @NotBlank
    private String nivel;


    public InstrumentoAlunoRequestDto() {
    }

    public InstrumentoAlunoRequestDto(Integer fkInstrumento, Integer fkAluno, String nivel) {
        this.fkInstrumento = fkInstrumento;
        this.fkAluno = fkAluno;
        this.nivel = nivel;
    }

    public Integer getFkInstrumento() {
        return fkInstrumento;
    }

    public void setFkInstrumento(Integer fkInstrumento) {
        this.fkInstrumento = fkInstrumento;
    }

    public Integer getFkAluno() {
        return fkAluno;
    }

    public void setFkAluno(Integer fkAluno) {
        this.fkAluno = fkAluno;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }
}
