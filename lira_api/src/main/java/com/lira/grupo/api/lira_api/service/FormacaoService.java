package com.lira.grupo.api.lira_api.service;

import com.lira.grupo.api.lira_api.entity.Formacao;
import com.lira.grupo.api.lira_api.exception.ResourceNotFoundException;
import com.lira.grupo.api.lira_api.repository.FormacaoRepository;
import org.springframework.stereotype.Service;

@Service
public class FormacaoService {

    private final FormacaoRepository formacaoRepository;

    public FormacaoService(FormacaoRepository formacaoRepository) {
        this.formacaoRepository = formacaoRepository;
    }

    public Formacao listarPorId(Integer id){
        return formacaoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Formação", id));
    }

    public Formacao cadastrar(Formacao formacao){
        return formacaoRepository.save(formacao);
    }

    public Formacao atualizar(Integer id, Formacao formacao){
        if (!formacaoRepository.existsById(id)){
            throw new ResourceNotFoundException("Formação", id);
        }

        formacao.setIdFormacao(id);
        return formacaoRepository.save(formacao);
    }
}
