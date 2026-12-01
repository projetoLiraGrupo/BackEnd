package com.lira.grupo.api.lira_api.requestDto;

import com.lira.grupo.api.lira_api.entity.Professor;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

@Schema(description = "Dados para cadastrar ou atualizar uma formação")
public class FormacaoRequestDto {

    @Schema(
            description = "Nome do curso",
            examples = "Música"
    )
    @NotBlank
    private String curso;

    @Schema(
            description = "Instituição onde a formação foi realizada",
            examples = "Universidade de São Paulo"
    )
    @NotBlank
    private String instituicao;

    @Schema(
            description = "Grau da formação",
            examples = "Graduação"
    )
    @NotBlank
    private String grau;

    @Schema(
            description = "Situação da formação",
            examples = "Concluído"
    )
    @NotBlank
    private String status;

    @Schema(
            description = "Data de término da formação, no formato AAAA-MM-DD",
            examples = "2024-12-15"
    )
    @NotNull
    private LocalDate dtTermino;

    @Schema(
            description = "Identificador de um professor já cadastrado, ao qual a formação será vinculada",
            examples = "1"
    )
    @NotNull
    @Min(1)
    private Integer fkProfessor;


    public FormacaoRequestDto() {
    }


    public FormacaoRequestDto(String curso, String instituicao, String grau, String status, LocalDate dtTermino, Integer fkProfessor) {
        this.curso = curso;
        this.instituicao = instituicao;
        this.grau = grau;
        this.status = status;
        this.dtTermino = dtTermino;
        this.fkProfessor = fkProfessor;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public String getInstituicao() {
        return instituicao;
    }

    public void setInstituicao(String instituicao) {
        this.instituicao = instituicao;
    }

    public String getGrau() {
        return grau;
    }

    public void setGrau(String grau) {
        this.grau = grau;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getDtTermino() {
        return dtTermino;
    }

    public void setDtTermino(LocalDate dtTermino) {
        this.dtTermino = dtTermino;
    }

    public Integer getFkProfessor() {
        return fkProfessor;
    }

    public void setFkProfessor(Integer fkProfessor) {
        this.fkProfessor = fkProfessor;
    }
}
