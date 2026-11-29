package com.lira.grupo.api.lira_api.mapper;

import com.lira.grupo.api.lira_api.entity.Responsavel;
import com.lira.grupo.api.lira_api.requestDto.ResponsavelRequestDto;
import com.lira.grupo.api.lira_api.responseDto.ResponsavelResponseDto;

public class ResponsavelMapper {

    public static ResponsavelResponseDto toResponse(Responsavel responsavel){
        ResponsavelResponseDto responsavelResponseDto = new ResponsavelResponseDto();
        responsavelResponseDto.setIdResponsavel(responsavel.getIdResponsavel());
        responsavelResponseDto.setNome(responsavel.getNome());
        responsavelResponseDto.setTelefone(responsavel.getTelefone());
        responsavelResponseDto.setFkEndereco(responsavel.getFkEndereco());

        return responsavelResponseDto;
    }

    public static Responsavel toEntity(ResponsavelRequestDto responsavelRequestDto){
        Responsavel entity = new Responsavel();
        entity.setNome(responsavelRequestDto.getNome());
        entity.setTelefone(responsavelRequestDto.getTelefone());
        entity.setFkEndereco(responsavelRequestDto.getFkEndereco());

        return entity;
    }
}
