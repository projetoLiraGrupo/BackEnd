package com.lira.grupo.api.lira_api.mapper;

import com.lira.grupo.api.lira_api.entity.Aluno;
import com.lira.grupo.api.lira_api.entity.Suporte;
import com.lira.grupo.api.lira_api.requestDto.SuporteRequestDto;
import com.lira.grupo.api.lira_api.responseDto.AlunoResponseDto;
import com.lira.grupo.api.lira_api.responseDto.EnderecoResponseDto;
import com.lira.grupo.api.lira_api.responseDto.SuporteResponseDto;

import java.util.ArrayList;
import java.util.List;

public class SuporteMapper {

    public static SuporteResponseDto toResponse(Suporte entity){
        SuporteResponseDto dto = new SuporteResponseDto();
        dto.setIdSuporte(entity.getIdSuporte());
        dto.setNivel(entity.getNivel());
        dto.setTipo(entity.getTipo());
        dto.setDescricao(entity.getDescricao());
        dto.setFkAluno(AlunoMapper.toResponseDto(entity.getFkAluno()));

        return dto;
    }

    public static List<SuporteResponseDto> toResponse(List<Suporte> entitys){
        List<SuporteResponseDto> dtos = new ArrayList<>();

        for (Suporte entity : entitys) {
            dtos.add(toResponse(entity));
        }

        return dtos;
    }

    public static Suporte toEntity(SuporteRequestDto requestDto){
        Suporte entity = new Suporte();
        entity.setNivel(requestDto.getNivel());
        entity.setTipo(requestDto.getTipo());
        entity.setDescricao(requestDto.getDescricao());
        entity.setFkAluno(requestDto.getFkAluno());

        return entity;
    }
}
