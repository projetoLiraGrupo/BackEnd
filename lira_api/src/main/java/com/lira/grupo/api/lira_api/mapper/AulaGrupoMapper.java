package com.lira.grupo.api.lira_api.mapper;

import com.lira.grupo.api.lira_api.entity.Aula;
import com.lira.grupo.api.lira_api.entity.AulaGrupo;
import com.lira.grupo.api.lira_api.requestDto.AulaGrupoRequestDto;
import com.lira.grupo.api.lira_api.responseDto.AulaGrupoResponseDto;

import java.util.ArrayList;
import java.util.List;

public class AulaGrupoMapper {

    public static AulaGrupoResponseDto toResponse(AulaGrupo entity){
        AulaGrupoResponseDto dto = new AulaGrupoResponseDto();
        dto.setIdAulaGrupo(entity.getIdAulaGrupo());
        dto.setAula(entity.getFkAula());
        dto.setInicioEm(entity.getInicioEm());
        dto.setTerminoEm(entity.getTerminoEm());
        dto.setQtdMaxAulo(entity.getQtdAlunoMax());
        return dto;
    }

    public static List<AulaGrupoResponseDto> toResponse(List<AulaGrupo> entitys){
        List<AulaGrupoResponseDto> dtos = new ArrayList<>();
        for (AulaGrupo entity : entitys) {
            dtos.add(toResponse(entity));
        }
        return dtos;
    }

    public static AulaGrupo toEntity(AulaGrupoRequestDto request){
        AulaGrupo entity = new AulaGrupo();
        entity.setInicioEm(request.getInicioEm());
        entity.setTerminoEm(request.getTerminoEm());
        entity.setQtdAlunoMax(request.getQtdAlunoMax());
        Aula aula = new Aula();
        aula.setIdAula(request.getFkAula());
        entity.setFkAula(aula);
        return entity;
    }


}
