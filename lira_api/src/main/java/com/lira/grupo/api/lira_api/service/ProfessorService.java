package com.lira.grupo.api.lira_api.service;

import com.lira.grupo.api.lira_api.entity.Endereco;
import com.lira.grupo.api.lira_api.entity.Professor;
import com.lira.grupo.api.lira_api.exception.ResourceNotFoundException;
import com.lira.grupo.api.lira_api.repository.EnderecoRepository;
import com.lira.grupo.api.lira_api.repository.ProfessorRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProfessorService {

    private final ProfessorRepository professorRepository;
    private final EnderecoRepository enderecoRepository;

    public ProfessorService(ProfessorRepository professorRepository, EnderecoRepository enderecoRepository) {
        this.professorRepository = professorRepository;
        this.enderecoRepository = enderecoRepository;
    }


    public List<Professor> listar(){
        return professorRepository.findAll();
    }

    public Professor listarPorId(Integer id){
        return professorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Professor", id));
    }

    public Professor cadastrar(Professor professor, Integer fkEndereco){
        professor.setFkEndereco(buscarEndereco(fkEndereco));
        return professorRepository.save(professor);
    }

    public Professor atualizar(Integer id, Professor professor, Integer fkEndereco){
        if (!professorRepository.existsById(id)){
            throw new ResourceNotFoundException("Professor", id);
        }
        professor.setIdProfessor(id);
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

}
