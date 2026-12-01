package com.lira.grupo.api.lira_api.entity;

import jakarta.persistence.*;

@Entity
public class InstrumentoProfessor {

    @Id
    @GeneratedValue
    private Integer idInstrumentoProfessor;

    @ManyToOne
    @JoinColumn(name = "fk_professor")
    private Professor professor;

    @ManyToOne
    @JoinColumn(name = "fk_instrumento")
    private Instrumento instrumento;


    public InstrumentoProfessor() {
    }

    public InstrumentoProfessor(Integer idInstrumentoProfessor, Professor professor, Instrumento instrumento) {
        this.idInstrumentoProfessor = idInstrumentoProfessor;
        this.professor = professor;
        this.instrumento = instrumento;
    }

    public Integer getIdInstrumentoProfessor() {
        return idInstrumentoProfessor;
    }

    public void setIdInstrumentoProfessor(Integer idInstrumentoProfessor) {
        this.idInstrumentoProfessor = idInstrumentoProfessor;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public Instrumento getInstrumento() {
        return instrumento;
    }

    public void setInstrumento(Instrumento instrumento) {
        this.instrumento = instrumento;
    }
}
