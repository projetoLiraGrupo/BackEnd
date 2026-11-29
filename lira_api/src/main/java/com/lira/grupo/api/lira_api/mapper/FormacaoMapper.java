package com.lira.grupo.api.lira_api.mapper;

import com.lira.grupo.api.lira_api.entity.Formacao;
import com.lira.grupo.api.lira_api.entity.Professor;
import com.lira.grupo.api.lira_api.requestDto.FormacaoRequestDto;
import com.lira.grupo.api.lira_api.responseDto.FormacaoResponseDto;
import com.lira.grupo.api.lira_api.responseDto.ProfessorResponseDto;

import java.util.List;

public class FormacaoMapper {

    public static FormacaoResponseDto toResponse(Formacao entity){
        FormacaoResponseDto dto = new FormacaoResponseDto();
        dto.setIdFormacao(entity.getIdFormacao());
        dto.setCurso(entity.getCurso());
        dto.setInstituicao(entity.getInstituicao());
        dto.setGrau(entity.getGrau());
        dto.setStatus(entity.getStatus());
        dto.setDtTermino(entity.getDtTermino());
        dto.setFkProfessor(entity.getFkProfessor());

        return dto;
    }

    public static Formacao toEntity(FormacaoRequestDto requestDto){
        Formacao entity = new Formacao();
        entity.setCurso(requestDto.getCurso());
        entity.setInstituicao(requestDto.getInstituicao());
        entity.setGrau(requestDto.getGrau());
        entity.setStatus(requestDto.getStatus());
        entity.setDtTermino(requestDto.getDtTermino());
        entity.setFkProfessor(requestDto.getFkProfessor());

        return entity;
    }
}
