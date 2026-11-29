package com.lira.grupo.api.lira_api.responseDto;

import com.lira.grupo.api.lira_api.entity.Endereco;
import jakarta.persistence.*;

public class ResponsavelResponseDto {

    private Integer idResponsavel;
    private String nome;
    private String telefone;
    private Endereco fkEndereco;

    public ResponsavelResponseDto(Integer idResponsavel, String nome, String telefone, Endereco fkEndereco) {
        this.idResponsavel = idResponsavel;
        this.nome = nome;
        this.telefone = telefone;
        this.fkEndereco = fkEndereco;
    }

    public ResponsavelResponseDto() {
    }

    public Integer getIdResponsavel() {
        return idResponsavel;
    }

    public void setIdResponsavel(Integer idResponsavel) {
        this.idResponsavel = idResponsavel;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public Endereco getFkEndereco() {
        return fkEndereco;
    }

    public void setFkEndereco(Endereco fkEndereco) {
        this.fkEndereco = fkEndereco;
    }
}
