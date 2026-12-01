package com.lira.grupo.api.lira_api.service;

import com.lira.grupo.api.lira_api.entity.Formacao;
import com.lira.grupo.api.lira_api.entity.Professor;
import com.lira.grupo.api.lira_api.exception.ResourceNotFoundException;
import com.lira.grupo.api.lira_api.repository.FormacaoRepository;
import com.lira.grupo.api.lira_api.repository.ProfessorRepository;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class FormacaoService {

    private final FormacaoRepository formacaoRepository;
    private final ProfessorRepository professorRepository;

    public FormacaoService(FormacaoRepository formacaoRepository, ProfessorRepository professorRepository) {
        this.formacaoRepository = formacaoRepository;
        this.professorRepository = professorRepository;
    }

    public Formacao listarPorId(Integer id){
        return formacaoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Formação", id));
    }

    public Formacao cadastrar(Formacao formacao, Integer fkProfessor){
        formacao.setFkProfessor(buscarProfessor(fkProfessor));
        return formacaoRepository.save(formacao);
    }

    public Formacao atualizar(Integer id, Formacao formacao, Integer fkProfessor){
        if (!formacaoRepository.existsById(id)){
            throw new ResourceNotFoundException("Formação", id);
        }
        formacao.setIdFormacao(id);
        formacao.setFkProfessor(buscarProfessor(fkProfessor));
        return formacaoRepository.save(formacao);
    }

    // valida exeção
    public Professor buscarProfessor(Integer fkProfessor){
        Optional<Professor> professor = professorRepository.findById(fkProfessor);
        if(professor.isEmpty()){
            throw new ResourceNotFoundException("Professor", fkProfessor);
        }
        return professor.get();
    }
}
