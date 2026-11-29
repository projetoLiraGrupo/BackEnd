package com.lira.grupo.api.lira_api.responseDto;

import com.lira.grupo.api.lira_api.entity.Endereco;

import java.time.LocalDateTime;

public class AdminResponseDto {

    private Integer idAdmin;
    private LocalDateTime criadoEm;
    private LocalDateTime atualizadoEm;
    private String adminNome;
    private String adminEmail;
    private String adminSenha;
    private Endereco fkEndereco;


    public AdminResponseDto() {
    }


    public AdminResponseDto(Integer idAdmin, LocalDateTime criadoEm, LocalDateTime atualizadoEm, String adminNome, String adminEmail, String adminSenha, Endereco fkEndereco) {
        this.idAdmin = idAdmin;
        this.criadoEm = criadoEm;
        this.atualizadoEm = atualizadoEm;
        this.adminNome = adminNome;
        this.adminEmail = adminEmail;
        this.adminSenha = adminSenha;
        this.fkEndereco = fkEndereco;
    }

    public Integer getIdAdmin() {
        return idAdmin;
    }

    public void setIdAdmin(Integer idAdmin) {
        this.idAdmin = idAdmin;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }

    public void setCriadoEm(LocalDateTime criadoEm) {
        this.criadoEm = criadoEm;
    }

    public LocalDateTime getAtualizadoEm() {
        return atualizadoEm;
    }

    public void setAtualizadoEm(LocalDateTime atualizadoEm) {
        this.atualizadoEm = atualizadoEm;
    }

    public String getAdminNome() {
        return adminNome;
    }

    public void setAdminNome(String adminNome) {
        this.adminNome = adminNome;
    }

    public String getAdminEmail() {
        return adminEmail;
    }

    public void setAdminEmail(String adminEmail) {
        this.adminEmail = adminEmail;
    }

    public String getAdminSenha() {
        return adminSenha;
    }

    public void setAdminSenha(String adminSenha) {
        this.adminSenha = adminSenha;
    }

    public Endereco getFkEndereco() {
        return fkEndereco;
    }

    public void setFkEndereco(Endereco fkEndereco) {
        this.fkEndereco = fkEndereco;
    }
}
