package com.lira.grupo.api.lira_api.service;

import com.lira.grupo.api.lira_api.entity.Professor;
import com.lira.grupo.api.lira_api.exception.ResourceNotFoundException;
import com.lira.grupo.api.lira_api.repository.ProfessorRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProfessorService {

    private final ProfessorRepository professorRepository;

    public ProfessorService(ProfessorRepository professorRepository) {
        this.professorRepository = professorRepository;
    }

    public List<Professor> listar(){
        return professorRepository.findAll();
    }

    public Professor listarPorId(Integer id){
        return professorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Professor", id));
    }

    public Professor cadastrar(Professor professor){
        return professorRepository.save(professor);
    }

    public Professor atualizar(Integer id, Professor professor){
        if (!professorRepository.existsById(id)){
            throw new ResourceNotFoundException("Professor", id);
        }

        professor.setIdProfessor(id);
        return professorRepository.save(professor);
    }

    public void deletar(Integer id){
        if (!professorRepository.existsById(id)){
            throw new ResourceNotFoundException("Professor", id);
        }

        professorRepository.deleteById(id);
    }


}
