package com.lira.grupo.api.lira_api.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.lira.grupo.api.lira_api.config.security.Perfil;
import com.lira.grupo.api.lira_api.config.security.UsuarioAutenticavel;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "aluno")
// Algumas respostas embutem a entidade Aluno: nunca devolver a senha nem os campos de login.
@JsonIgnoreProperties(
        value = {"alunoSenha", "password", "username", "authorities", "accountNonExpired",
                "accountNonLocked", "credentialsNonExpired", "enabled", "idUsuario", "nomeUsuario", "perfil"},
        allowSetters = true
)
public class Aluno implements UsuarioAutenticavel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_aluno")
    private Integer idAluno;

    @CreationTimestamp
    @Column(name = "criado_em", nullable = false)
    private LocalDateTime criadoEm;

    @UpdateTimestamp
    @Column(name = "atualizado_em", nullable = true)
    private LocalDateTime atualizadoEm;

    @Column(name = "aluno_nome", nullable = false, length = 100)
    private String alunoNome;

    @Column(name = "aluno_email", nullable = false, unique = true, length = 100)
    private String alunoEmail;

    @Column(name = "aluno_senha", nullable = false)
    private String alunoSenha;

    @Column(name = "aluno_cpf", nullable = false, unique = true, length = 14)
    private String alunoCpf;

    @Column(name = "aluno_possui_responsavel", nullable = false)
    private Boolean alunoPossuiResponsavel = false;

    @Column(name = "data_de_nascimento", nullable = false)
    private LocalDate dataDeNascimento;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "fk_endereco", nullable = false)
    private Endereco endereco;

    public Aluno() {
    }

    @Override
    public Integer getIdUsuario() {
        return idAluno;
    }

    @Override
    public String getNomeUsuario() {
        return alunoNome;
    }

    @Override
    public Perfil getPerfil() {
        return Perfil.ALUNO;
    }

    @Override
    public String getPassword() {
        return alunoSenha;
    }

    @Override
    public String getUsername() {
        return alunoEmail;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    public Integer getIdAluno() {
        return idAluno;
    }

    public void setIdAluno(Integer idAluno) {
        this.idAluno = idAluno;
    }

    public String getAlunoNome() {
        return alunoNome;
    }

    public void setAlunoNome(String alunoNome) {
        this.alunoNome = alunoNome;
    }

    public String getAlunoEmail() {
        return alunoEmail;
    }

    public void setAlunoEmail(String alunoEmail) {
        this.alunoEmail = alunoEmail;
    }

    public String getAlunoSenha() {
        return alunoSenha;
    }

    public void setAlunoSenha(String alunoSenha) {
        this.alunoSenha = alunoSenha;
    }

    public String getAlunoCpf() {
        return alunoCpf;
    }

    public void setAlunoCpf(String alunoCpf) {
        this.alunoCpf = alunoCpf;
    }

    public Boolean getAlunoPossuiResponsavel() {
        return alunoPossuiResponsavel;
    }

    public void setAlunoPossuiResponsavel(Boolean alunoPossuiResponsavel) {
        this.alunoPossuiResponsavel = alunoPossuiResponsavel;
    }

    public LocalDate getDataDeNascimento() {
        return dataDeNascimento;
    }

    public void setDataDeNascimento(LocalDate dataDeNascimento) {
        this.dataDeNascimento = dataDeNascimento;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }
}
