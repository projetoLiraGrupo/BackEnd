package com.lira.grupo.api.lira_api.mapper;

import com.lira.grupo.api.lira_api.entity.InstrumentoAluno;
import com.lira.grupo.api.lira_api.entity.InstrumentoProfessor;
import com.lira.grupo.api.lira_api.requestDto.InstrumentoProfessorRequestDto;
import com.lira.grupo.api.lira_api.requestDto.InstrumentoRequestDto;
import com.lira.grupo.api.lira_api.responseDto.InstrumentoProfessorResponseDto;
import com.lira.grupo.api.lira_api.responseDto.InstrumentoResponseDto;
import com.lira.grupo.api.lira_api.responseDto.ProfessorResponseDto;

import java.util.ArrayList;
import java.util.List;

public class InstrumentoProfessorMapper {
    public static InstrumentoProfessorResponseDto toResponse(InstrumentoProfessor entity){
        InstrumentoProfessorResponseDto dto = new InstrumentoProfessorResponseDto();
        dto.setIdInstrumentoProfessor(entity.getIdInstrumentoProfessor());

        ProfessorResponseDto professor = ProfessorMapper.toResponse(entity.getProfessor());
        dto.setIdProfessor(professor);

        InstrumentoResponseDto instrumento = InstrumentoMapper.toResponse(entity.getInstrumento());
        dto.setIdInstrumento(instrumento);

        return dto;
    }

    public static List<InstrumentoProfessorResponseDto> toResponse(List<InstrumentoProfessor> entitys){
        List<InstrumentoProfessorResponseDto> dtos = new ArrayList<>();
        for (InstrumentoProfessor entity : entitys) {
            InstrumentoProfessorResponseDto dto = new InstrumentoProfessorResponseDto();
            dto.setIdInstrumentoProfessor(entity.getIdInstrumentoProfessor());

            ProfessorResponseDto professor = ProfessorMapper.toResponse(entity.getProfessor());
            dto.setIdProfessor(professor);

            InstrumentoResponseDto instrumento = InstrumentoMapper.toResponse(entity.getInstrumento());
            dto.setIdInstrumento(instrumento);

            dtos.add(dto);
        }
        return dtos;
    }

    public static InstrumentoProfessor toEntity(InstrumentoProfessorRequestDto request){
        InstrumentoProfessor entity = new InstrumentoProfessor();
        entity.setIdInstrumentoProfessor(null);
        return entity;
    }
}
