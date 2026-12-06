package com.lira.grupo.api.lira_api.service;

import com.lira.grupo.api.lira_api.entity.Endereco;
import com.lira.grupo.api.lira_api.entity.Responsavel;
import com.lira.grupo.api.lira_api.exception.ResourceNotFoundException;
import com.lira.grupo.api.lira_api.repository.EnderecoRepository;
import com.lira.grupo.api.lira_api.repository.ResponsavelRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ResponsavelService {

    private final ResponsavelRepository responsavelRepository;
    private final EnderecoRepository enderecoRepository;

    public ResponsavelService(ResponsavelRepository responsavelRepository, EnderecoRepository enderecoRepository) {
        this.responsavelRepository = responsavelRepository;
        this.enderecoRepository = enderecoRepository;
    }


    public List<Responsavel> listarResponsaveis(){
        return responsavelRepository.findAll();
    }

    public Responsavel buscarPorId(Integer id){
        return responsavelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Responsável", id));
    }

    public Responsavel cadastrar(Responsavel responsavel, Integer fkEndereco){
        responsavel.setFkEndereco(buscarEndereco(fkEndereco));
        return responsavelRepository.save(responsavel);
    }

    public Responsavel atualizar(Integer id, Responsavel responsavel, Integer fkEndereco){
        if (!responsavelRepository.existsById(id)){
            throw new ResourceNotFoundException("Responsável", id);
        }
        responsavel.setFkEndereco(buscarEndereco(fkEndereco));
        responsavel.setIdResponsavel(id);
        return responsavelRepository.save(responsavel);
    }

    public void deletar(Integer id){
        if (!responsavelRepository.existsById(id)){
            throw new ResourceNotFoundException("Responsável", id);
        }

        responsavelRepository.deleteById(id);
    }


    // Validações de exceptions
    public Endereco buscarEndereco(Integer idEndereco){
        Optional<Endereco> endereco = enderecoRepository.findById(idEndereco);
        if(endereco.isEmpty()){
            throw new ResourceNotFoundException("Endereço", idEndereco);
        }
        return endereco.get();
    }
}
