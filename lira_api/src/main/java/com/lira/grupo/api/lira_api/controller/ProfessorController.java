package com.lira.grupo.api.lira_api.controller;

import com.lira.grupo.api.lira_api.entity.Professor;
import com.lira.grupo.api.lira_api.mapper.FormacaoMapper;
import com.lira.grupo.api.lira_api.mapper.ProfessorMapper;
import com.lira.grupo.api.lira_api.requestDto.ProfessorRequestDto;
import com.lira.grupo.api.lira_api.responseDto.FormacaoResponseDto;
import com.lira.grupo.api.lira_api.responseDto.ProfessorResponseDto;
import com.lira.grupo.api.lira_api.service.ProfessorService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/professores")
public class ProfessorController {

    private final ProfessorService professorService;

    public ProfessorController(ProfessorService professorService) {
        this.professorService = professorService;
    }

    @GetMapping
    public ResponseEntity<List<ProfessorResponseDto>> listar(){
        List<Professor> professores = professorService.listar();
        return ResponseEntity.status(200).body(ProfessorMapper.toResponse(professores));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProfessorResponseDto> listarPorId(@PathVariable Integer id){
        Professor professor = professorService.listarPorId(id);
        return ResponseEntity.status(200).body(ProfessorMapper.toResponse(professor));
    }

    @PostMapping
    public ResponseEntity<ProfessorResponseDto> cadastrar(@Valid @RequestBody ProfessorRequestDto professorParaCadastrar){
        Professor professor = ProfessorMapper.toEntity(professorParaCadastrar);
        return ResponseEntity.status(201).body(ProfessorMapper.toResponse(professorService.cadastrar(professor, professorParaCadastrar.getFkEndereco())));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProfessorResponseDto> atualizar(
            @Valid @RequestBody ProfessorRequestDto professorParaAtualizar, @PathVariable Integer id){
        Professor professor = ProfessorMapper.toEntity(professorParaAtualizar);
        return ResponseEntity.status(200).body(ProfessorMapper.toResponse(professorService.atualizar(id, professor, professorParaAtualizar.getFkEndereco())));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Integer id){
        professorService.deletar(id);
        return ResponseEntity.noContent().build();
    }

//    @GetMapping()
//    public ResponseEntity<List<ProfessorResponseDto>> buscarPorFormacaoParametrizada(
//            @RequestParam(required = false) String curso,
//            @RequestParam(required = false) String instituicao,
//            @RequestParam(required = false) String grau,
//            @RequestParam(required = false)
//            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dtTermino
//    ){
//        List<Professor> professores = professorService.buscarPorFormacao(curso, instituicao, grau, dtTermino);
//        return ResponseEntity.status(200).body(ProfessorMapper.toResponse(professores));
//    }

}
