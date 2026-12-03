package com.lira.grupo.api.lira_api.mapper;

import com.lira.grupo.api.lira_api.entity.Aluno;
import com.lira.grupo.api.lira_api.entity.Instrumento;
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
        entity.setNivel(requestDto.getNivel());
        Aluno aluno = new Aluno();
        aluno.setIdAluno(requestDto.getFkAluno());
        entity.setFkAluno(aluno);

        Instrumento instrumento = new Instrumento();
        instrumento.setIdInstrumento(requestDto.getFkInstrumento());
        entity.setFkInstrumento(instrumento);

        return entity;
    }
}
