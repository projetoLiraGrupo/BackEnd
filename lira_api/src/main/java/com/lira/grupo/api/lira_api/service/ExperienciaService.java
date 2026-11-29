package com.lira.grupo.api.lira_api.service;

import com.lira.grupo.api.lira_api.entity.Experiencia;
import com.lira.grupo.api.lira_api.exception.ResourceNotFoundException;
import com.lira.grupo.api.lira_api.repository.ExperienciaRepository;
import org.springframework.stereotype.Service;

@Service
public class ExperienciaService {

    private final ExperienciaRepository experienciaRepository;

    public ExperienciaService(ExperienciaRepository experienciaRepository) {
        this.experienciaRepository = experienciaRepository;
    }

    public Experiencia listarPorId(Integer id){
        return experienciaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Experiência", id));
    }

    public Experiencia cadastrar(Experiencia experiencia){
        return experienciaRepository.save(experiencia);
    }

    public Experiencia atualizar(Integer id, Experiencia experiencia){
        if (!experienciaRepository.existsById(id)){
            throw new ResourceNotFoundException("Experiência", id);
        }

        experiencia.setIdExperiencia(id);
        return experienciaRepository.save(experiencia);
    }
}
