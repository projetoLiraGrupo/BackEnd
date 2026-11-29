package com.lira.grupo.api.lira_api.controller;

import com.lira.grupo.api.lira_api.entity.Instrumento;
import com.lira.grupo.api.lira_api.mapper.InstrumentoMapper;
import com.lira.grupo.api.lira_api.requestDto.InstrumentoRequestDto;
import com.lira.grupo.api.lira_api.responseDto.InstrumentoResponseDto;
import com.lira.grupo.api.lira_api.service.InstrumentoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/instrumentos")
public class InstrumentoController {

    private final InstrumentoService instrumentoService;

    public InstrumentoController(InstrumentoService instrumentoService) {
        this.instrumentoService = instrumentoService;
    }

    @GetMapping
    public ResponseEntity<List<InstrumentoResponseDto>> listar(){
        return ResponseEntity.status(200).body(InstrumentoMapper.toResponse(instrumentoService.listar()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<InstrumentoResponseDto> listarPorId(@PathVariable Integer id){
        return ResponseEntity.status(200).body(InstrumentoMapper.toResponse(instrumentoService.listarPorId(id)));
    }

    @PostMapping
    public ResponseEntity<InstrumentoResponseDto> cadastrar(@Valid @RequestBody InstrumentoRequestDto requestDto){
        Instrumento instrumento = InstrumentoMapper.toEntity(requestDto);
        return ResponseEntity.status(201).body(InstrumentoMapper.toResponse(instrumentoService.cadastrar(instrumento)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InstrumentoResponseDto> atualizar(
            @Valid @RequestBody InstrumentoRequestDto requestDto, @PathVariable Integer id){
        Instrumento instrumento = InstrumentoMapper.toEntity(requestDto);
        return ResponseEntity.status(200).body(InstrumentoMapper.toResponse(instrumentoService.atualizar(id, instrumento)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Integer id){
        instrumentoService.deletar(id);
        return ResponseEntity.noContent().build();
    }

}
