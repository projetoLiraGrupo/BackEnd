package com.lira.grupo.api.lira_api.service;

import com.lira.grupo.api.lira_api.entity.InstrumentoAluno;
import com.lira.grupo.api.lira_api.exception.ResourceNotFoundException;
import com.lira.grupo.api.lira_api.repository.InstrumentoAlunoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstrumentoAlunoService {

    private final InstrumentoAlunoRepository instrumentoAlunoRepository;

    public InstrumentoAlunoService(InstrumentoAlunoRepository instrumentoAlunoRepository) {
        this.instrumentoAlunoRepository = instrumentoAlunoRepository;
    }


    public List<InstrumentoAluno> listar(){
        return instrumentoAlunoRepository.findAll();
    }

    public InstrumentoAluno listarPorId(Integer id){
        return instrumentoAlunoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Instrumento Aluno", id));
    }

    public InstrumentoAluno cadastrar(InstrumentoAluno instrumentoAluno){
        return instrumentoAlunoRepository.save(instrumentoAluno);
    }

    public InstrumentoAluno atualizar(Integer id, InstrumentoAluno instrumentoAluno){
        if (!instrumentoAlunoRepository.existsById(id)){
            throw new ResourceNotFoundException("Instrumento Aluno", id);
        }

        instrumentoAluno.setIdInstrumentoAluno(id);
        return instrumentoAlunoRepository.save(instrumentoAluno);
    }

    public void deletar(Integer id){
        if (!instrumentoAlunoRepository.existsById(id)){
            throw new ResourceNotFoundException("Instrumento Aluno", id);
        }

        instrumentoAlunoRepository.deleteById(id);
    }
}
