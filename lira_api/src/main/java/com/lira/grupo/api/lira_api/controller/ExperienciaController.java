package com.lira.grupo.api.lira_api.controller;

import com.lira.grupo.api.lira_api.entity.Experiencia;
import com.lira.grupo.api.lira_api.mapper.ExperienciaMapper;
import com.lira.grupo.api.lira_api.requestDto.ExperienciaRequestDto;
import com.lira.grupo.api.lira_api.responseDto.ExperienciaResponseDto;
import com.lira.grupo.api.lira_api.service.ExperienciaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/experiencias")
public class ExperienciaController {

    private final ExperienciaService experienciaService;

    public ExperienciaController(ExperienciaService experienciaService) {
        this.experienciaService = experienciaService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExperienciaResponseDto> listarPorId(@PathVariable Integer id){
        return ResponseEntity.status(200).body(ExperienciaMapper.toResponse(experienciaService.listarPorId(id)));
    }

    @PostMapping
    public ResponseEntity<ExperienciaResponseDto> cadastrar(@Valid @RequestBody ExperienciaRequestDto requestDto){
        Experiencia experiencia = ExperienciaMapper.toEntity(requestDto);
        return ResponseEntity.status(200).body(ExperienciaMapper.toResponse(experienciaService.cadastrar(experiencia)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExperienciaResponseDto> atualizar(
            @Valid @RequestBody ExperienciaRequestDto requestDto, @PathVariable Integer id){
        Experiencia experiencia = ExperienciaMapper.toEntity(requestDto);
        return ResponseEntity.status(200).body(ExperienciaMapper.toResponse(experienciaService.atualizar(id, experiencia)));
    }
}
