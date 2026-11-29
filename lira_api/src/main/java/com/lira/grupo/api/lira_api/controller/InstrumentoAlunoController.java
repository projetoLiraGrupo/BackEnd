package com.lira.grupo.api.lira_api.controller;

import com.lira.grupo.api.lira_api.entity.InstrumentoAluno;
import com.lira.grupo.api.lira_api.mapper.InstrumentoAlunoMapper;
import com.lira.grupo.api.lira_api.requestDto.InstrumentoAlunoRequestDto;
import com.lira.grupo.api.lira_api.responseDto.InstrumentoAlunoResponseDto;
import com.lira.grupo.api.lira_api.service.InstrumentoAlunoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/intrumentosAlunos")
public class InstrumentoAlunoController {

    private final InstrumentoAlunoService instrumentoAlunoService;

    public InstrumentoAlunoController(InstrumentoAlunoService instrumentoAlunoService) {
        this.instrumentoAlunoService = instrumentoAlunoService;
    }

    @GetMapping
    public ResponseEntity<List<InstrumentoAlunoResponseDto>> listar(){
        return ResponseEntity.status(200).body(InstrumentoAlunoMapper.toResponse(instrumentoAlunoService.listar()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<InstrumentoAlunoResponseDto> listarPorId(@PathVariable Integer id){
        return ResponseEntity.status(200).body(InstrumentoAlunoMapper.toResponse(instrumentoAlunoService.listarPorId(id)));
    }

    @PostMapping
    public ResponseEntity<InstrumentoAlunoResponseDto> cadastrar(@Valid @RequestBody InstrumentoAlunoRequestDto requestDto){
        InstrumentoAluno instrumentoAluno = InstrumentoAlunoMapper.toEntity(requestDto);
        return ResponseEntity.status(201).body(
                InstrumentoAlunoMapper.toResponse(instrumentoAlunoService.cadastrar(instrumentoAluno)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InstrumentoAlunoResponseDto> atualizar(
            @Valid @RequestBody InstrumentoAlunoRequestDto requestDto, @PathVariable Integer id){
        InstrumentoAluno instrumentoAluno = InstrumentoAlunoMapper.toEntity(requestDto);
        return ResponseEntity.status(200).body(
                InstrumentoAlunoMapper.toResponse(instrumentoAlunoService.atualizar(id, instrumentoAluno)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Integer id){
        instrumentoAlunoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
