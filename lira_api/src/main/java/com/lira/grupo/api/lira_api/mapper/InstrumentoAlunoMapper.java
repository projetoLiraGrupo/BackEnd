package com.lira.grupo.api.lira_api.mapper;

import com.lira.grupo.api.lira_api.entity.InstrumentoAluno;
import com.lira.grupo.api.lira_api.requestDto.InstrumentoAlunoRequestDto;
import com.lira.grupo.api.lira_api.responseDto.InstrumentoAlunoResponseDto;

import java.util.ArrayList;
import java.util.List;

public class InstrumentoAlunoMapper {

    public static InstrumentoAlunoResponseDto toResponse(InstrumentoAluno entity){
        InstrumentoAlunoResponseDto dto = new InstrumentoAlunoResponseDto();
        dto.setIdInstrumentoAluno(entity.getIdInstrumentoAluno());
        dto.setNivel(entity.getNivel());
        dto.setFkAluno(entity.getFkAluno());
        dto.setFkInstrumento(entity.getFkInstrumento());

        return dto;
    }

    public static List<InstrumentoAlunoResponseDto> toResponse(List<InstrumentoAluno> entitys){
        List<InstrumentoAlunoResponseDto> dtos = new ArrayList<>();
        for (InstrumentoAluno entity : entitys) {
            InstrumentoAlunoResponseDto dto = new InstrumentoAlunoResponseDto();
            dto.setIdInstrumentoAluno(entity.getIdInstrumentoAluno());
            dto.setNivel(entity.getNivel());
            dto.setFkAluno(entity.getFkAluno());
            dto.setFkInstrumento(entity.getFkInstrumento());

            dtos.add(dto);
        }

        return dtos;
    }

    public static InstrumentoAluno toEntity(InstrumentoAlunoRequestDto requestDto){
        InstrumentoAluno entity = new InstrumentoAluno();
        entity.setIdInstrumentoAluno(requestDto.getIdInstrumentoAluno());
        entity.setNivel(requestDto.getNivel());
        entity.setFkAluno(requestDto.getFkAluno());
        entity.setFkInstrumento(requestDto.getFkInstrumento());

        return entity;
    }
}
