package com.lira.grupo.api.lira_api.service;

import com.lira.grupo.api.lira_api.entity.Aluno;
import com.lira.grupo.api.lira_api.entity.Instrumento;
import com.lira.grupo.api.lira_api.entity.InstrumentoAluno;
import com.lira.grupo.api.lira_api.exception.ResourceNotFoundException;
import com.lira.grupo.api.lira_api.repository.AlunoRepository;
import com.lira.grupo.api.lira_api.repository.InstrumentoAlunoRepository;
import com.lira.grupo.api.lira_api.repository.InstrumentoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InstrumentoAlunoService {

    private final InstrumentoAlunoRepository instrumentoAlunoRepository;
    private final AlunoRepository alunoRepository;
    private final InstrumentoRepository instrumentoRepository;

    public InstrumentoAlunoService(InstrumentoAlunoRepository instrumentoAlunoRepository, AlunoRepository alunoRepository, InstrumentoRepository instrumentoRepository) {
        this.instrumentoAlunoRepository = instrumentoAlunoRepository;
        this.alunoRepository = alunoRepository;
        this.instrumentoRepository = instrumentoRepository;
    }

    public List<InstrumentoAluno> listar(){
        return instrumentoAlunoRepository.findAll();
    }

    public InstrumentoAluno listarPorId(Integer id){
        return instrumentoAlunoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Instrumento Aluno", id));
    }

    public InstrumentoAluno cadastrar(InstrumentoAluno instrumentoAluno){
        // Os temporarios armazenam apenas a FK
        Instrumento instrumentoTemporario = instrumentoAluno.getFkInstrumento();
        Aluno alunoTemporario = instrumentoAluno.getFkAluno();

        // Busca o Objeto e validam com base no id - objeto temporario
        instrumentoAluno.setFkAluno(buscaAluno(alunoTemporario.getIdAluno()));
        instrumentoAluno.setFkInstrumento(buscarInstrumento(instrumentoTemporario.getIdInstrumento()));
        return instrumentoAlunoRepository.save(instrumentoAluno);
    }

    public InstrumentoAluno atualizar(Integer id, InstrumentoAluno instrumentoAluno){
        if (!instrumentoAlunoRepository.existsById(id)){
            throw new ResourceNotFoundException("Instrumento Aluno", id);
        }
        instrumentoAluno.setIdInstrumentoAluno(id);

        // Os temporarios armazenam apenas a FK
        Instrumento instrumentoTemporario = instrumentoAluno.getFkInstrumento();
        Aluno alunoTemporario = instrumentoAluno.getFkAluno();

        // Busca o Objeto e validam com base no id - objeto temporario
        instrumentoAluno.setFkAluno(buscaAluno(alunoTemporario.getIdAluno()));
        instrumentoAluno.setFkInstrumento(buscarInstrumento(instrumentoTemporario.getIdInstrumento()));

        return instrumentoAlunoRepository.save(instrumentoAluno);
    }

    public void deletar(Integer id){
        if (!instrumentoAlunoRepository.existsById(id)){
            throw new ResourceNotFoundException("Instrumento Aluno", id);
        }

        instrumentoAlunoRepository.deleteById(id);
    }

    // Lança exeção
    public Aluno buscaAluno(Integer fkAluno){
        Optional<Aluno> aluno = alunoRepository.findById(fkAluno);
        if(aluno.isEmpty()){
            throw new ResourceNotFoundException("Aluno", fkAluno);
        }
        return aluno.get();
    }

    public Instrumento buscarInstrumento(Integer fkInstrumento){
        Optional<Instrumento> instrumento = instrumentoRepository.findById(fkInstrumento);
        if(instrumento.isEmpty()){
            throw new ResourceNotFoundException("Instrumento", fkInstrumento);
        }
        return instrumento.get();
    }

}
