package com.lira.grupo.api.lira_api.responseDto;

import com.lira.grupo.api.lira_api.entity.Aluno;
import com.lira.grupo.api.lira_api.entity.Instrumento;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Representa os dados retornados pela API relacionado ao vínculo entre instrumento e aluno")
public class InstrumentoAlunoResponseDto {

    @Schema(
            description = "Identificador do vínculo entre instrumento e aluno",
            examples = "1"
    )
    private Integer idInstrumentoAluno;

    @Schema(
            description = "Instrumento vinculado ao aluno",
            implementation = InstrumentoResponseDto.class
    )
    private Instrumento fkInstrumento;

    @Schema(
            description = "Aluno vinculado ao instrumento",
            implementation = AlunoResponseDto.class
    )
    private Aluno fkAluno;

    @Schema(
            description = "Nível do aluno no instrumento",
            examples = "Iniciante"
    )
    private String nivel;


    public InstrumentoAlunoResponseDto() {
    }


    public InstrumentoAlunoResponseDto(Integer idInstrumentoAluno, Instrumento fkInstrumento, Aluno fkAluno, String nivel) {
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
