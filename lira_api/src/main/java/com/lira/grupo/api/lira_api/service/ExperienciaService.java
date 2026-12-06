package com.lira.grupo.api.lira_api.service;

import com.lira.grupo.api.lira_api.entity.Experiencia;
import com.lira.grupo.api.lira_api.entity.Professor;
import com.lira.grupo.api.lira_api.exception.ResourceNotFoundException;
import com.lira.grupo.api.lira_api.repository.ExperienciaRepository;
import com.lira.grupo.api.lira_api.repository.ProfessorRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ExperienciaService {

    private final ExperienciaRepository experienciaRepository;
    private final ProfessorRepository professorRepository;

    public ExperienciaService(ExperienciaRepository experienciaRepository, ProfessorRepository professorRepository) {
        this.experienciaRepository = experienciaRepository;
        this.professorRepository = professorRepository;
    }

    public Experiencia listarPorId(Integer id){
        return experienciaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Experiência", id));
    }

    public Experiencia cadastrar(Experiencia experiencia, Integer fkProfessor){
        experiencia.setFkProfessor(buscarProfessor(fkProfessor));
        return experienciaRepository.save(experiencia);
    }

    public Experiencia atualizar(Integer id, Experiencia experiencia, Integer fkProfessor){
        if (!experienciaRepository.existsById(id)){
            throw new ResourceNotFoundException("Experiência", id);
        }
        experiencia.setIdExperiencia(id);
        experiencia.setFkProfessor(buscarProfessor(fkProfessor));
        return experienciaRepository.save(experiencia);
    }

    // Valida exeção
    public Professor buscarProfessor(Integer fkProfessor){
        Optional<Professor> professor = professorRepository.findById(fkProfessor);
        if(professor.isEmpty()){
            throw new ResourceNotFoundException("Professor", fkProfessor);
        }
        return professor.get();
    }
}
