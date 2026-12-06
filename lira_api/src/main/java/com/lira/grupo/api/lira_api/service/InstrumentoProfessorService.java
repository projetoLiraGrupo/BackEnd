package com.lira.grupo.api.lira_api.service;

import com.lira.grupo.api.lira_api.entity.Aluno;
import com.lira.grupo.api.lira_api.entity.Instrumento;
import com.lira.grupo.api.lira_api.entity.InstrumentoProfessor;
import com.lira.grupo.api.lira_api.entity.Professor;
import com.lira.grupo.api.lira_api.exception.ResourceNotFoundException;
import com.lira.grupo.api.lira_api.repository.InstrumentoProfessorRepository;
import com.lira.grupo.api.lira_api.repository.InstrumentoRepository;
import com.lira.grupo.api.lira_api.repository.ProfessorRepository;
import org.hibernate.id.IntegralDataTypeHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InstrumentoProfessorService {
    private final InstrumentoProfessorRepository instrumentoProfessorRepository;
    private final ProfessorRepository professorRepository;
    private final InstrumentoRepository instrumentoRepository;

    public InstrumentoProfessorService(InstrumentoProfessorRepository instrumentoProfessorRepository, ProfessorRepository professorRepository, InstrumentoRepository instrumentoRepository) {
        this.instrumentoProfessorRepository = instrumentoProfessorRepository;
        this.professorRepository = professorRepository;
        this.instrumentoRepository = instrumentoRepository;
    }

    public InstrumentoProfessor cadastrar(InstrumentoProfessor entity, Integer idProfessor, Integer idInstrumento){
        validaChavesEstrangeiras(idProfessor, idInstrumento);
        Professor professor = professorRepository.getById(idProfessor);
        Instrumento instrumento = instrumentoRepository.getById(idInstrumento);
        entity.setProfessor(professor);
        entity.setInstrumento(instrumento);
        return instrumentoProfessorRepository.save(entity);
    }

    public InstrumentoProfessor atualizar(Integer idInstrumentoProfessor, Integer idProfessor, Integer idInstrumento){
        InstrumentoProfessor entity = buscaInstrumentoProfessor(idInstrumentoProfessor);
        validaChavesEstrangeiras(idProfessor, idInstrumento);
        Professor professor = professorRepository.getById(idProfessor);
        Instrumento instrumento = instrumentoRepository.getById(idInstrumento);
        entity.setProfessor(professor);
        entity.setInstrumento(instrumento);
        return instrumentoProfessorRepository.save(entity);
    }

    public List<InstrumentoProfessor> listarTodos(){
        return instrumentoProfessorRepository.findAll();
    }
    public InstrumentoProfessor buscarPorId(Integer id) {
        return buscaInstrumentoProfessor(id);
    }

    public void deletar(Integer id) {
        InstrumentoProfessor entity = buscaInstrumentoProfessor(id);
        instrumentoProfessorRepository.deleteById(entity.getIdInstrumentoProfessor());
    }

    public void validaChavesEstrangeiras(Integer idProfessor, Integer idInstrumento){
        if(!professorRepository.existsById(idProfessor)){
            throw new ResourceNotFoundException("Professor", idProfessor);
        }
        if(!instrumentoRepository.existsById(idInstrumento)){
            throw new ResourceNotFoundException("Instrumento", idInstrumento);
        }
    }
    private InstrumentoProfessor buscaInstrumentoProfessor(Integer id) {
        return instrumentoProfessorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Instrumento Professor", id));
    }
}
