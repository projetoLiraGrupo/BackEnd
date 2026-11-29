package com.lira.grupo.api.lira_api.service;

import com.lira.grupo.api.lira_api.entity.Responsavel;
import com.lira.grupo.api.lira_api.exception.ResourceNotFoundException;
import com.lira.grupo.api.lira_api.repository.ResponsavelRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ResponsavelService {

    private final ResponsavelRepository responsavelRepository;

    public ResponsavelService(ResponsavelRepository responsavelRepository) {
        this.responsavelRepository = responsavelRepository;
    }

    public List<Responsavel> listarResponsaveis(){
        return responsavelRepository.findAll();
    }

    public Responsavel buscarPorId(Integer id){
        return responsavelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Responsável", id));
    }

    public Responsavel cadastrar(Responsavel responsavel){
        return responsavelRepository.save(responsavel);
    }

    public Responsavel atualizar(Integer id, Responsavel responsavelParaAtualizar){
        if (!responsavelRepository.existsById(id)){
            throw new ResourceNotFoundException("Responsável", id);
        }

        responsavelParaAtualizar.setIdResponsavel(id);
        return responsavelRepository.save(responsavelParaAtualizar);
    }

    public void deletar(Integer id){
        if (!responsavelRepository.existsById(id)){
            throw new ResourceNotFoundException("Responsável", id);
        }

        responsavelRepository.deleteById(id);
    }
}
