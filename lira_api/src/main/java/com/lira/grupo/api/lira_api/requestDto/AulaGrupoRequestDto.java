package com.lira.grupo.api.lira_api.requestDto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Schema(description = "Dados para cadastrar ou atualizar uma aula em grupo")
public class AulaGrupoRequestDto {

    @Schema(
            description = "Identificador de uma aula já cadastrada, à qual a aula em grupo será vinculada",
            examples = "1"
    )
    @NotNull(message = "A aula é obrigatória")
    @Min(value = 1, message = "O identificador da aula deve ser no minimo 1")
    private Integer fkAula;

    @Schema(
            description = "Data e hora de início da aula em grupo, no formato AAAA-MM-DDThh:mm:ss. Deve ser uma data futura",
            examples = "2026-12-20T14:00:00"
    )
    @NotNull(message = "A data e hora de início são obrigatórias")
    @Future(message = "O início deve ser uma data futura")
    private LocalDateTime inicioEm;

    @Schema(
            description = "Data e hora de término da aula em grupo, no formato AAAA-MM-DDThh:mm:ss. Deve ser uma data futura",
            examples = "2026-12-20T15:00:00"
    )
    @NotNull(message = "A data e hora de término são obrigatórias")
    @Future(message = "O término deve ser uma data futura")
    private LocalDateTime terminoEm;

    @Schema(
            description = "Quantidade máxima de alunos permitida na aula em grupo",
            examples = "10"
    )
    @NotNull(message = "A quantidade máxima de alunos é obrigatória")
    @Min(value = 1, message = "A quantidade máxima deve ser no mínimo 1")
    private Integer qtdAlunoMax;

    public AulaGrupoRequestDto(Integer fkAula, LocalDateTime inicioEm, LocalDateTime terminoEm, Integer qtdAlunoMax) {
        this.fkAula = fkAula;
        this.inicioEm = inicioEm;
        this.terminoEm = terminoEm;
        this.qtdAlunoMax = qtdAlunoMax;
    }

    public AulaGrupoRequestDto() {
    }

    public Integer getFkAula() {
        return fkAula;
    }

    public void setFkAula(Integer fkAula) {
        this.fkAula = fkAula;
    }

    public LocalDateTime getInicioEm() {
        return inicioEm;
    }

    public void setInicioEm(LocalDateTime inicioEm) {
        this.inicioEm = inicioEm;
    }

    public LocalDateTime getTerminoEm() {
        return terminoEm;
    }

    public void setTerminoEm(LocalDateTime terminoEm) {
        this.terminoEm = terminoEm;
    }

    public Integer getQtdAlunoMax() {
        return qtdAlunoMax;
    }

    public void setQtdAlunoMax(Integer qtdAlunoMax) {
        this.qtdAlunoMax = qtdAlunoMax;
    }
}
