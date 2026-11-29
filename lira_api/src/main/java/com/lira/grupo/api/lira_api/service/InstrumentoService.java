package com.lira.grupo.api.lira_api.service;

import com.lira.grupo.api.lira_api.entity.Instrumento;
import com.lira.grupo.api.lira_api.exception.ResourceNotFoundException;
import com.lira.grupo.api.lira_api.repository.InstrumentoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstrumentoService {

    private final InstrumentoRepository instrumentoRepository;

    public InstrumentoService(InstrumentoRepository instrumentoRepository) {
        this.instrumentoRepository = instrumentoRepository;
    }

    public List<Instrumento> listar(){
        return instrumentoRepository.findAll();
    }

    public Instrumento listarPorId(Integer id){
        return instrumentoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Instrumento", id));
    }

    public Instrumento cadastrar(Instrumento instrumento){
        return instrumentoRepository.save(instrumento);
    }

    public Instrumento atualizar(Integer id, Instrumento instrumento){
        if (!instrumentoRepository.existsById(id)){
            throw new ResourceNotFoundException("Instrumento", id);
        }

        instrumento.setIdInstrumento(id);
        return instrumentoRepository.save(instrumento);
    }

    public void deletar(Integer id){
        if (!instrumentoRepository.existsById(id)){
            throw new ResourceNotFoundException("Instrumento", id);
        }

        instrumentoRepository.deleteById(id);
    }
}
