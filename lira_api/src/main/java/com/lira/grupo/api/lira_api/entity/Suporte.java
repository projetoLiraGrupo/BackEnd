package com.lira.grupo.api.lira_api.entity;

import jakarta.persistence.*;

@Entity
public class Suporte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_suporte")
    private Integer idSuporte;

    @Column(name = "nivel")
    private String nivel;

    @Column(name = "descricao")
    private String descricao;

    @Column(name = "tipo")
    private String tipo;

    @ManyToOne
    @JoinColumn(name = "fk_aluno")
    private Aluno fkAluno;

    public Suporte() {
    }

    public Suporte(Integer idSuporte, String nivel, String descricao, String tipo, Aluno fkAluno) {
        this.idSuporte = idSuporte;
        this.nivel = nivel;
        this.descricao = descricao;
        this.tipo = tipo;
        this.fkAluno = fkAluno;
    }

    public Integer getIdSuporte() {
        return idSuporte;
    }

    public void setIdSuporte(Integer idSuporte) {
        this.idSuporte = idSuporte;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Aluno getFkAluno() {
        return fkAluno;
    }

    public void setFkAluno(Aluno fkAluno) {
        this.fkAluno = fkAluno;
    }
}
