package com.lira.grupo.api.lira_api.service;

import com.lira.grupo.api.lira_api.entity.Endereco;
import com.lira.grupo.api.lira_api.entity.Professor;
import com.lira.grupo.api.lira_api.exception.ConflictException;
import com.lira.grupo.api.lira_api.exception.ResourceNotFoundException;
import com.lira.grupo.api.lira_api.repository.EnderecoRepository;
import com.lira.grupo.api.lira_api.repository.ProfessorRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

@Service
public class ProfessorService {

    private final ProfessorRepository professorRepository;
    private final EnderecoRepository enderecoRepository;
    private final PasswordEncoder passwordEncoder;

    public ProfessorService(
            ProfessorRepository professorRepository,
            EnderecoRepository enderecoRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.professorRepository = professorRepository;
        this.enderecoRepository = enderecoRepository;
        this.passwordEncoder = passwordEncoder;
    }


    public List<Professor> listar(){
        return professorRepository.findAll();
    }

    public Professor listarPorId(Integer id){
        return professorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Professor", id));
    }

    public Professor cadastrar(Professor professor, Integer fkEndereco){
        professor.setEmail(normalizarEmail(professor.getEmail()));
        if (professorRepository.existsByEmailIgnoreCase(professor.getEmail())) {
            throw new ConflictException("Já existe um professor cadastrado com este e-mail.");
        }
        professor.setSenha(passwordEncoder.encode(professor.getSenha()));
        professor.setFkEndereco(buscarEndereco(fkEndereco));
        if (professor.getCriadoEm() == null) {
            professor.setCriadoEm(LocalDate.now());
        }
        return professorRepository.save(professor);
    }

    public Professor atualizar(Integer id, Professor professor, Integer fkEndereco){
        Professor atual = listarPorId(id);
        if (professor.getCriadoEm() == null) {
            // PUT substitui o registro inteiro: sem data no corpo, mantém a do cadastro.
            professor.setCriadoEm(atual.getCriadoEm());
        }
        professor.setEmail(normalizarEmail(professor.getEmail()));
        if (professorRepository.existsByEmailIgnoreCaseAndIdProfessorNot(professor.getEmail(), id)) {
            throw new ConflictException("Já existe outro professor cadastrado com este e-mail.");
        }
        professor.setIdProfessor(id);
        professor.setSenha(passwordEncoder.encode(professor.getSenha()));
        professor.setFkEndereco(buscarEndereco(fkEndereco));
        return professorRepository.save(professor);
    }

    public void deletar(Integer id){
        if (!professorRepository.existsById(id)){
            throw new ResourceNotFoundException("Professor", id);
        }

        professorRepository.deleteById(id);
    }

    // Valida exeção
    public Endereco buscarEndereco(Integer fkEndereco){
        Optional<Endereco> endereco = enderecoRepository.findById(fkEndereco);
        if(endereco.isEmpty()){
            throw new ResourceNotFoundException("Endereço", fkEndereco);
        }
        return endereco.get();
    }

    private String normalizarEmail(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }

}
