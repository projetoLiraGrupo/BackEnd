package com.lira.grupo.api.lira_api.mapper;

import com.lira.grupo.api.lira_api.entity.Instrumento;
import com.lira.grupo.api.lira_api.requestDto.InstrumentoRequestDto;
import com.lira.grupo.api.lira_api.responseDto.InstrumentoResponseDto;

import java.util.ArrayList;
import java.util.List;

public class InstrumentoMapper {

    public static InstrumentoResponseDto toResponse(Instrumento entity){
        InstrumentoResponseDto dto = new InstrumentoResponseDto();
        dto.setIdInstrumento(entity.getIdInstrumento());
        dto.setNome(entity.getNome());
        dto.setDescricao(entity.getDescricao());

        return dto;
    }

    public static List<InstrumentoResponseDto> toResponse(List<Instrumento> entitys){
        List<InstrumentoResponseDto> dtos = new ArrayList<>();

        for (Instrumento entity : entitys) {
            InstrumentoResponseDto dto = new InstrumentoResponseDto();
            dto.setIdInstrumento(entity.getIdInstrumento());
            dto.setNome(entity.getNome());
            dto.setDescricao(entity.getDescricao());

            dtos.add(dto);
        }

        return dtos;
    }

    public static Instrumento toEntity(InstrumentoRequestDto requestDto){
        Instrumento entity = new Instrumento();
        entity.setNome(requestDto.getNome());
        entity.setDescricao(requestDto.getDescricao());

        return entity;
    }
}
