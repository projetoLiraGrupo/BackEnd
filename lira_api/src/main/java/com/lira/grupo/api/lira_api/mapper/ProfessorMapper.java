package com.lira.grupo.api.lira_api.mapper;

import com.lira.grupo.api.lira_api.entity.Endereco;
import com.lira.grupo.api.lira_api.entity.Professor;
import com.lira.grupo.api.lira_api.requestDto.ProfessorRequestDto;
import com.lira.grupo.api.lira_api.responseDto.EnderecoResponseDto;
import com.lira.grupo.api.lira_api.responseDto.ProfessorResponseDto;

import java.util.ArrayList;
import java.util.List;

public class ProfessorMapper{

    public static ProfessorResponseDto toResponse(Professor entity){
        ProfessorResponseDto dto = new ProfessorResponseDto();
        dto.setIdProfessor(entity.getIdProfessor());
        dto.setNome(entity.getNome());
        dto.setEmail(entity.getEmail());
        dto.setTelefone(entity.getTelefone());
        dto.setCriadoEm(entity.getCriadoEm());
            EnderecoResponseDto enderecoResponseDto = new EnderecoResponseDto();
            enderecoResponseDto.setIdEndereco(entity.getFkEndereco().getIdEndereco());
            enderecoResponseDto.setCep(entity.getFkEndereco().getCep());
            enderecoResponseDto.setLogradouro(entity.getFkEndereco().getLogradouro());
            enderecoResponseDto.setNumero(entity.getFkEndereco().getNumero());
            enderecoResponseDto.setComplemento(entity.getFkEndereco().getComplemento());
            dto.setFkEndereco(enderecoResponseDto);

            return dto;
    }

    public static List<ProfessorResponseDto> toResponse(List<Professor> entitys){
        List<ProfessorResponseDto> dtos = new ArrayList<>();

        for (Professor entity : entitys) {
            ProfessorResponseDto dto = new ProfessorResponseDto();
            dto.setIdProfessor(entity.getIdProfessor());
            dto.setNome(entity.getNome());
            dto.setEmail(entity.getEmail());
            dto.setTelefone(entity.getTelefone());
            dto.setCriadoEm(entity.getCriadoEm());
            EnderecoResponseDto enderecoResponseDto = new EnderecoResponseDto();
            enderecoResponseDto.setIdEndereco(entity.getFkEndereco().getIdEndereco());
            enderecoResponseDto.setCep(entity.getFkEndereco().getCep());
            enderecoResponseDto.setLogradouro(entity.getFkEndereco().getLogradouro());
            enderecoResponseDto.setNumero(entity.getFkEndereco().getNumero());
            enderecoResponseDto.setComplemento(entity.getFkEndereco().getComplemento());
            dto.setFkEndereco(enderecoResponseDto);

            dtos.add(dto);
        }

        return dtos;
    }

    public static Professor toEntity(ProfessorRequestDto requestDto){
        Professor professor = new Professor();
        professor.setNome(requestDto.getNome());
        professor.setEmail(requestDto.getEmail());
        professor.setTelefone(requestDto.getTelefone());
        professor.setCriadoEm(requestDto.getCriadoEm());
        Endereco endereco = new Endereco();
        endereco.setIdEndereco(requestDto.getFkEndereco().getIdEndereco());
        endereco.setCep(requestDto.getFkEndereco().getCep());
        endereco.setLogradouro(requestDto.getFkEndereco().getLogradouro());
        endereco.setNumero(requestDto.getFkEndereco().getNumero());
        endereco.setComplemento(requestDto.getFkEndereco().getComplemento());
        professor.setFkEndereco(endereco);

        return professor;
    }
}
