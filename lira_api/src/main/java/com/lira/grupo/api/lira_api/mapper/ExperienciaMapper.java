package com.lira.grupo.api.lira_api.mapper;

import com.lira.grupo.api.lira_api.entity.Experiencia;
import com.lira.grupo.api.lira_api.requestDto.ExperienciaRequestDto;
import com.lira.grupo.api.lira_api.responseDto.ExperienciaResponseDto;

public class ExperienciaMapper {

    public static ExperienciaResponseDto toResponse(Experiencia entity){
        ExperienciaResponseDto dto = new ExperienciaResponseDto();
        dto.setIdExperiencia(entity.getIdExperiencia());
        dto.setExperiencia(entity.getExperiencia());
        dto.setInicioEm(entity.getInicioEm());
        dto.setTerminoEm(entity.getTerminoEm());
        dto.setFkProfessor(entity.getFkProfessor());

        return dto;
    }

    public static Experiencia toEntity(ExperienciaRequestDto requestDto){
        Experiencia entity = new Experiencia();
        entity.setExperiencia(requestDto.getExperiencia());
        entity.setInicioEm(requestDto.getInicioEm());
        entity.setTerminoEm(requestDto.getTerminoEm());
        entity.setFkProfessor(requestDto.getFkProfessor());

        return entity;
    }
}
