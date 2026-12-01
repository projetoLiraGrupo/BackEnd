package com.lira.grupo.api.lira_api.mapper;

import com.lira.grupo.api.lira_api.entity.InstrumentoAluno;
import com.lira.grupo.api.lira_api.entity.InstrumentoProfessor;
import com.lira.grupo.api.lira_api.requestDto.InstrumentoProfessorRequestDto;
import com.lira.grupo.api.lira_api.requestDto.InstrumentoRequestDto;
import com.lira.grupo.api.lira_api.responseDto.InstrumentoProfessorResponseDto;

import java.util.ArrayList;
import java.util.List;

public class InstrumentoProfessorMapper {
    public static InstrumentoProfessorResponseDto toResponse(InstrumentoProfessor entity){
        InstrumentoProfessorResponseDto dto = new InstrumentoProfessorResponseDto();
        dto.setIdProfessor(entity.getProfessor().getIdProfessor());
        dto.setIdInstrumento(entity.getInstrumento().getIdInstrumento());
        dto.setIdInstrumentoProfessor(entity.getIdInstrumentoProfessor());
        return dto;
    }

    public static InstrumentoProfessor toEntity(InstrumentoProfessorRequestDto request){
        InstrumentoProfessor entity = new InstrumentoProfessor();
        entity.setIdInstrumentoProfessor(null);
        return entity;
    }
}
