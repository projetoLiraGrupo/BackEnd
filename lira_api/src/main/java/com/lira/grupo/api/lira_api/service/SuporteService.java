package com.lira.grupo.api.lira_api.service;

import com.lira.grupo.api.lira_api.entity.Suporte;
import com.lira.grupo.api.lira_api.exception.ResourceNotFoundException;
import com.lira.grupo.api.lira_api.repository.SuporteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SuporteService {

    private final SuporteRepository suporteRepository;

    public SuporteService(SuporteRepository suporteRepository) {
        this.suporteRepository = suporteRepository;
    }

    public List<Suporte> listar(){
        return suporteRepository.findAll();
    }

    public Suporte listarPorId(Integer id){
        return suporteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Suporte", id));
    }

    public Suporte cadastrar(Suporte suporte){
        return suporteRepository.save(suporte);
    }

    public Suporte atualizar(Integer id, Suporte suporteParaAtualizar){
        if (!suporteRepository.existsById(id)){
            throw new ResourceNotFoundException("Suporte", id);
        }

        suporteParaAtualizar.setIdSuporte(id);
        return suporteRepository.save(suporteParaAtualizar);
    }

    public void deletar(Integer id){
        if (!suporteRepository.existsById(id)){
            throw new ResourceNotFoundException("Suporte", id);
        }

        suporteRepository.deleteById(id);
    }
}
