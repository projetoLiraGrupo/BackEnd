package com.lira.grupo.api.lira_api.mapper;

import com.lira.grupo.api.lira_api.entity.Admin;
import com.lira.grupo.api.lira_api.requestDto.AdminRequestDto;
import com.lira.grupo.api.lira_api.responseDto.AdminResponseDto;
import com.lira.grupo.api.lira_api.responseDto.EnderecoResponseDto;

import java.util.ArrayList;
import java.util.List;

public class AdminMapper {

    public static AdminResponseDto toResponse(Admin entity){
        AdminResponseDto dto = new AdminResponseDto();
        dto.setIdAdmin(entity.getIdAdmin());
        dto.setAdminNome(entity.getadminNome());
        dto.setAdminEmail(entity.getAdminEmail());
        dto.setCriadoEm(entity.getCriadoEm());
        dto.setAtualizadoEm(entity.getAtualizadoEm());
        dto.setAdminSenha(entity.getAdminSenha());
        dto.setFkEndereco(entity.getFkEndereco());

        return dto;
    }

    public static List<AdminResponseDto> toResponse(List<Admin> entitys){
        List<AdminResponseDto> dtos = new ArrayList<>();

        for (Admin entity : entitys) {
            AdminResponseDto dto = new AdminResponseDto();
            dto.setIdAdmin(entity.getIdAdmin());
            dto.setAdminNome(entity.getadminNome());
            dto.setAdminEmail(entity.getAdminEmail());
            dto.setCriadoEm(entity.getCriadoEm());
            dto.setAtualizadoEm(entity.getAtualizadoEm());
            dto.setAdminSenha(entity.getAdminSenha());
            dto.setFkEndereco(entity.getFkEndereco());

            dtos.add(dto);
        }

        return dtos;
    }

    public static Admin toEntity(AdminRequestDto requestDto){
        Admin entity = new Admin();
        entity.setAdminNome(requestDto.getAdminNome());
        entity.setAdminEmail(requestDto.getAdminEmail());
        entity.setCriadoEm(requestDto.getCriadoEm());
        entity.setAtualizadoEm(requestDto.getAtualizadoEm());
        entity.setAdminSenha(requestDto.getAdminSenha());
        entity.setFkEndereco(requestDto.getFkEndereco());

        return entity;
    }
}
