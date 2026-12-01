package com.lira.grupo.api.lira_api.responseDto;

import com.lira.grupo.api.lira_api.entity.Aluno;
import com.lira.grupo.api.lira_api.entity.Instrumento;

public class InstrumentoProfessorResponseDto {

    private Integer idInstrumentoProfessor;
    private Integer idProfessor;
    private Integer idInstrumento;

    public InstrumentoProfessorResponseDto() {
    }

    public InstrumentoProfessorResponseDto(Integer idInstrumentoProfessor, Integer idProfessor, Integer idInstrumento) {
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

    public Integer getIdProfessor() {
        return idProfessor;
    }

    public void setIdProfessor(Integer idProfessor) {
        this.idProfessor = idProfessor;
    }

    public Integer getIdInstrumento() {
        return idInstrumento;
    }

    public void setIdInstrumento(Integer idInstrumento) {
        this.idInstrumento = idInstrumento;
    }
}
