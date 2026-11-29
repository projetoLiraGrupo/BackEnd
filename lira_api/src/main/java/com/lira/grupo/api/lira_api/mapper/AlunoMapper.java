
package com.lira.grupo.api.lira_api.mapper;

import com.lira.grupo.api.lira_api.entity.Aluno;
import com.lira.grupo.api.lira_api.requestDto.AlunoRequestDto;
import com.lira.grupo.api.lira_api.responseDto.AlunoResponseDto;
import org.springframework.stereotype.Component;

@Component
public class AlunoMapper {

    public static AlunoResponseDto toResponseDto(Aluno aluno) {
        return new AlunoResponseDto(
                aluno.getAlunoNome(),
                aluno.getAlunoEmail(),
                aluno.getAlunoCpf()
        );
    }

    public static Aluno toEntity(AlunoRequestDto dto) {
        Aluno aluno = new Aluno();
        updateEntity(dto, aluno);
        return aluno;
    }

    public static void updateEntity(AlunoRequestDto dto, Aluno aluno) {
        aluno.setAlunoNome(dto.getAlunoNome());
        aluno.setAlunoEmail(dto.getAlunoEmail());
        aluno.setAlunoCpf(normalizarCpf(dto.getAlunoCpf()));
        aluno.setDataDeNascimento(dto.getDataDeNascimento());
        aluno.setAlunoPossuiResponsavel(
                dto.getAlunoPossuiResponsavel()
        );
    }

    public void updatePartialEntity(AlunoRequestDto dto, Aluno aluno) {
        if (dto.getAlunoNome() != null) {
            aluno.setAlunoNome(dto.getAlunoNome());
        }

        if (dto.getAlunoEmail() != null) {
            aluno.setAlunoEmail(dto.getAlunoEmail());
        }

        if (dto.getAlunoCpf() != null) {
            aluno.setAlunoCpf(normalizarCpf(dto.getAlunoCpf()));
        }

        if (dto.getDataDeNascimento() != null) {
            aluno.setDataDeNascimento(dto.getDataDeNascimento());
        }

        if (dto.getAlunoPossuiResponsavel() != null) {
            aluno.setAlunoPossuiResponsavel(
                    dto.getAlunoPossuiResponsavel()
            );
        }
    }

    public static String normalizarCpf(String cpf) {
        if (cpf == null) {
            return null;
        }

        return cpf.replaceAll("\\D", "");
    }
}
