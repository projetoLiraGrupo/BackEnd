package com.lira.grupo.api.lira_api.service;

import com.lira.grupo.api.lira_api.entity.Aula;
import com.lira.grupo.api.lira_api.entity.AulaGrupo;
import com.lira.grupo.api.lira_api.exception.ResourceNotFoundException;
import com.lira.grupo.api.lira_api.repository.AulaGrupoRepository;
import com.lira.grupo.api.lira_api.repository.AulaRepository;
import com.lira.grupo.api.lira_api.requestDto.AulaGrupoRequestDto;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class AulaGrupoService {
    private final AulaRepository aulaRepository;
    private final AulaGrupoRepository aulaGrupoRepository;

    public AulaGrupoService(AulaRepository aulaRepository, AulaGrupoRepository aulaGrupoRepository) {
        this.aulaRepository = aulaRepository;
        this.aulaGrupoRepository = aulaGrupoRepository;
    }

    public AulaGrupo cadastrar(AulaGrupo entity){
        validaDatas(entity);
        Integer idAula = entity.getFkAula().getIdAula();
        entity.setFkAula(buscarAula(idAula));
        return aulaGrupoRepository.save(entity);
    }

    public AulaGrupo atualizar(AulaGrupo entity, Integer idAulaGrupo){
        validaDatas(entity);
        if(!aulaGrupoRepository.existsById(idAulaGrupo)){
            throw new ResourceNotFoundException("AulaGrupo", idAulaGrupo);
        }
        Integer idAula = entity.getFkAula().getIdAula();
        entity.setFkAula(buscarAula(idAula));
        return aulaGrupoRepository.save(entity);
    }

    public void deletar(Integer idAulaGrupo){
        validaAulaGrupoExiste(idAulaGrupo);
        aulaRepository.deleteById(idAulaGrupo);
    }

    public List<AulaGrupo> buscarTodasAulasGrupo(){
        return aulaGrupoRepository.findAll();
    }

    public List<AulaGrupo> buscarTodasAulasGrupoFuturo(){
        LocalDateTime agora = LocalDateTime.now();
        return aulaGrupoRepository.findByInicioEmAfter(agora);
    }

    public List<AulaGrupo> buscarTodasAulasGrupoPassado(){
        LocalDateTime agora = LocalDateTime.now();
        return aulaGrupoRepository.findByInicioEmBefore(agora);
    }

    public AulaGrupo buscaAulaGrupoPorId(Integer id){
        validaAulaGrupoExiste(id);
        return aulaGrupoRepository.findById(id).get();
    }

    // valida exeção
    public void validaAulaGrupoExiste(Integer idAulaGrupo){
        if(!aulaGrupoRepository.existsById(idAulaGrupo)){
            throw new ResourceNotFoundException("AulaGrupo", idAulaGrupo);
        }
        return;
    }

    public Aula buscarAula(Integer idAula){
        Optional<Aula> aula = aulaRepository.findById(idAula);
        if(aula.isEmpty()){
            throw new ResourceNotFoundException("Aula", idAula);
        }
        return aula.get();
    }

    public void validaDatas(AulaGrupo entity){
        LocalDateTime agora = LocalDateTime.now();

        if (!entity.getInicioEm().isAfter(agora)) {
            throw new IllegalArgumentException(
                    "A data de início deve ser uma data futura."
            );
        }

        if (!entity.getTerminoEm().isAfter(entity.getInicioEm())) {
            throw new IllegalArgumentException(
                    "A data de término deve ser posterior à data de início."
            );
        }
    }
}
