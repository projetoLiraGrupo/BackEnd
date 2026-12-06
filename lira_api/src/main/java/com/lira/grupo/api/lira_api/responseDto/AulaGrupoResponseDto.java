package com.lira.grupo.api.lira_api.responseDto;

import com.lira.grupo.api.lira_api.entity.Aula;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Representa os dados retornados pela API relacionado à aula em grupo")
public class AulaGrupoResponseDto {

    @Schema(
            description = "Identificador da aula em grupo",
            examples = "1"
    )
    private Integer idAulaGrupo;

    @Schema(description = "Aula à qual a aula em grupo está vinculada")
    private Aula aula;

    @Schema(
            description = "Data e hora de início da aula em grupo, no formato AAAA-MM-DDThh:mm:ss",
            examples = "2026-12-20T14:00:00"
    )
    private LocalDateTime inicioEm;

    @Schema(
            description = "Data e hora de término da aula em grupo, no formato AAAA-MM-DDThh:mm:ss",
            examples = "2026-12-20T15:00:00"
    )
    private LocalDateTime terminoEm;

    @Schema(
            description = "Quantidade máxima de alunos permitida na aula em grupo",
            examples = "10"
    )
    private Integer qtdMaxAulo;

    public AulaGrupoResponseDto() {
    }

    public AulaGrupoResponseDto(Integer idAulaGrupo, Aula aula, LocalDateTime inicioEm, LocalDateTime terminoEm, Integer qtdMaxAulo) {
        this.idAulaGrupo = idAulaGrupo;
        this.aula = aula;
        this.inicioEm = inicioEm;
        this.terminoEm = terminoEm;
        this.qtdMaxAulo = qtdMaxAulo;
    }

    public Integer getIdAulaGrupo() {
        return idAulaGrupo;
    }

    public void setIdAulaGrupo(Integer idAulaGrupo) {
        this.idAulaGrupo = idAulaGrupo;
    }

    public Aula getAula() {
        return aula;
    }

    public void setAula(Aula aula) {
        this.aula = aula;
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

    public Integer getQtdMaxAulo() {
        return qtdMaxAulo;
    }

    public void setQtdMaxAulo(Integer qtdMaxAulo) {
        this.qtdMaxAulo = qtdMaxAulo;
    }
}
