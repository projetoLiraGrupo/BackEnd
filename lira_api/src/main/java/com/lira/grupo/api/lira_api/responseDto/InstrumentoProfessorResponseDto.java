package com.lira.grupo.api.lira_api.responseDto;

import com.lira.grupo.api.lira_api.entity.Aluno;
import com.lira.grupo.api.lira_api.entity.Instrumento;
import com.lira.grupo.api.lira_api.entity.Professor;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Representa os dados retornados pela API relacionado ao vínculo entre instrumento e professor")
public class InstrumentoProfessorResponseDto {

    @Schema(
            description = "Identificador do vínculo entre instrumento e professor",
            examples = "1"
    )
    private Integer idInstrumentoProfessor;

    @Schema(description = "Professor vinculado ao instrumento")
    private ProfessorResponseDto idProfessor;

    @Schema(description = "Instrumento vinculado ao professor")
    private InstrumentoResponseDto idInstrumento;

    public InstrumentoProfessorResponseDto() {
    }

    public InstrumentoProfessorResponseDto(Integer idInstrumentoProfessor, ProfessorResponseDto idProfessor, InstrumentoResponseDto idInstrumento) {
        this.idInstrumentoProfessor = idInstrumentoProfessor;
        this.idProfessor = idProfessor;
        this.idInstrumento = idInstrumento;
    }

    public Integer getIdInstrumentoProfessor() {
        return idInstrumentoProfessor;
    }

    public void setIdInstrumentoProfessor(Integer idInstrumentoProfessor) {
        this.idInstrumentoProfessor = idInstrumentoProfessor;
    }

    public ProfessorResponseDto getIdProfessor() {
        return idProfessor;
    }

    public void setIdProfessor(ProfessorResponseDto idProfessor) {
        this.idProfessor = idProfessor;
    }

    public InstrumentoResponseDto getIdInstrumento() {
        return idInstrumento;
    }

    public void setIdInstrumento(InstrumentoResponseDto idInstrumento) {
        this.idInstrumento = idInstrumento;
    }
}
