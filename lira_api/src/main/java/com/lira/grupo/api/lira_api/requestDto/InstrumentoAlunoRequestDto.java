package com.lira.grupo.api.lira_api.requestDto;

import com.lira.grupo.api.lira_api.entity.Aluno;
import com.lira.grupo.api.lira_api.entity.Instrumento;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class InstrumentoAlunoRequestDto {

    @NotNull
    private Integer idInstrumentoAluno;

    @NotNull
    private Instrumento fkInstrumento;

    @NotNull
    private Aluno fkAluno;

    @NotBlank
    private String nivel;


    public InstrumentoAlunoRequestDto() {
    }


    public InstrumentoAlunoRequestDto(Integer idInstrumentoAluno, Instrumento fkInstrumento, Aluno fkAluno, String nivel) {
        this.idInstrumentoAluno = idInstrumentoAluno;
        this.fkInstrumento = fkInstrumento;
        this.fkAluno = fkAluno;
        this.nivel = nivel;
    }

    public Integer getIdInstrumentoAluno() {
        return idInstrumentoAluno;
    }

    public void setIdInstrumentoAluno(Integer idInstrumentoAluno) {
        this.idInstrumentoAluno = idInstrumentoAluno;
    }

    public Instrumento getFkInstrumento() {
        return fkInstrumento;
    }

    public void setFkInstrumento(Instrumento fkInstrumento) {
        this.fkInstrumento = fkInstrumento;
    }

    public Aluno getFkAluno() {
        return fkAluno;
    }

    public void setFkAluno(Aluno fkAluno) {
        this.fkAluno = fkAluno;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }
}
