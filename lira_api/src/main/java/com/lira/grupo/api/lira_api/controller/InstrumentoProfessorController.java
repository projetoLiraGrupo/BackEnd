package com.lira.grupo.api.lira_api.controller;


import com.lira.grupo.api.lira_api.entity.InstrumentoProfessor;
import com.lira.grupo.api.lira_api.mapper.InstrumentoProfessorMapper;
import com.lira.grupo.api.lira_api.requestDto.InstrumentoProfessorRequestDto;
import com.lira.grupo.api.lira_api.responseDto.InstrumentoProfessorResponseDto;
import com.lira.grupo.api.lira_api.service.InstrumentoProfessorService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/intrumentosProfessor ")
public class InstrumentoProfessorController {

    private final InstrumentoProfessorService instrumentoProfessorService;

    public InstrumentoProfessorController(InstrumentoProfessorService instrumentoProfessorService) {
        this.instrumentoProfessorService = instrumentoProfessorService;
    }

    @PostMapping
    public ResponseEntity<InstrumentoProfessorResponseDto> cadastrar(
            @RequestBody @Valid InstrumentoProfessorRequestDto request
            ){
        InstrumentoProfessor instrumentoProfessor = InstrumentoProfessorMapper.toEntity(request);
        InstrumentoProfessor response = instrumentoProfessorService
                .cadastrar(instrumentoProfessor, request.getFkProfessor(), request.getFkInstrumento());
        return ResponseEntity.status(201).body(InstrumentoProfessorMapper.toResponse(response));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InstrumentoProfessorResponseDto> atualizar(
            @PathVariable Integer id,
            @RequestBody @Valid InstrumentoProfessorRequestDto request
    ){
        InstrumentoProfessor response = instrumentoProfessorService
                .atualizar(id, request.getFkProfessor(), request.getFkInstrumento());
        return ResponseEntity.status(200).body(InstrumentoProfessorMapper.toResponse(response));
    }

    @GetMapping
    public ResponseEntity<List<InstrumentoProfessorResponseDto>> listarTodos() {
        List<InstrumentoProfessorResponseDto> response = instrumentoProfessorService.listarTodos()
                .stream()
                .map(InstrumentoProfessorMapper::toResponse)
                .toList();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<InstrumentoProfessorResponseDto> buscarPorId(
            @PathVariable Integer id) {
        InstrumentoProfessor response = instrumentoProfessorService.buscarPorId(id);
        return ResponseEntity.ok(InstrumentoProfessorMapper.toResponse(response));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Integer id) {

        instrumentoProfessorService.deletar(id);

        return ResponseEntity.noContent().build();
    }

}


