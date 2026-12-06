package com.lira.grupo.api.lira_api.service;

import com.lira.grupo.api.lira_api.entity.Aluno;
import com.lira.grupo.api.lira_api.entity.Suporte;
import com.lira.grupo.api.lira_api.exception.ResourceNotFoundException;
import com.lira.grupo.api.lira_api.repository.AlunoRepository;
import com.lira.grupo.api.lira_api.repository.SuporteRepository;
import org.aspectj.apache.bcel.classfile.Module;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SuporteService {

    private final SuporteRepository suporteRepository;
    private final AlunoRepository alunoRepository;

    public SuporteService(SuporteRepository suporteRepository, AlunoRepository alunoRepository) {
        this.suporteRepository = suporteRepository;
        this.alunoRepository = alunoRepository;
    }


    public List<Suporte> listar(){
        return suporteRepository.findAll();
    }

    public Suporte listarPorId(Integer id){
        return suporteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Suporte", id));
    }

    public Suporte cadastrar(Suporte suporte, Integer fkAluno){
        suporte.setFkAluno(buscarAluno(fkAluno));
        return suporteRepository.save(suporte);
    }

    public Suporte atualizar(Integer id, Suporte suporteParaAtualizar, Integer fkAluno){
        if (!suporteRepository.existsById(id)){
            throw new ResourceNotFoundException("Suporte", id);
        }
        suporteParaAtualizar.setIdSuporte(id);
        suporteParaAtualizar.setFkAluno(buscarAluno(fkAluno));
        return suporteRepository.save(suporteParaAtualizar);
    }

    public void deletar(Integer id){
        if (!suporteRepository.existsById(id)){
            throw new ResourceNotFoundException("Suporte", id);
        }

        suporteRepository.deleteById(id);
    }

    // Valida exeções
    public Aluno buscarAluno(Integer id){
        Optional<Aluno> aluno = alunoRepository.findById(id);
        if(aluno.isEmpty()){
            throw new ResourceNotFoundException("Aluno", id);
        }
        return aluno.get();
    }
}
