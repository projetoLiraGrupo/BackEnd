package com.lira.grupo.api.lira_api.controller;

import com.lira.grupo.api.lira_api.entity.Suporte;
import com.lira.grupo.api.lira_api.mapper.SuporteMapper;
import com.lira.grupo.api.lira_api.requestDto.SuporteRequestDto;
import com.lira.grupo.api.lira_api.responseDto.SuporteResponseDto;
import com.lira.grupo.api.lira_api.service.SuporteService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/suportes")
public class SuporteController {

    private final SuporteService suporteService;

    public SuporteController(SuporteService suporteService) {
        this.suporteService = suporteService;
    }

    @GetMapping
    public ResponseEntity<List<SuporteResponseDto>> listar(){
        return ResponseEntity.status(200).body(SuporteMapper.toResponse(suporteService.listar()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<SuporteResponseDto> listarPorId(@PathVariable Integer id){
        return ResponseEntity.status(200).body(SuporteMapper.toResponse(suporteService.listarPorId(id)));
    }

    @PostMapping
    public ResponseEntity<SuporteResponseDto> cadastrar(@Valid @RequestBody SuporteRequestDto requestDto){
        Suporte suporte = SuporteMapper.toEntity(requestDto);
        return ResponseEntity.status(201).body(SuporteMapper.toResponse(suporteService.cadastrar(suporte, requestDto.getFkAluno())));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SuporteResponseDto> atualizar(
            @Valid @RequestBody SuporteRequestDto requestDto, @PathVariable Integer id){
        Suporte suporte = SuporteMapper.toEntity(requestDto);
        return ResponseEntity.status(200).body(SuporteMapper.toResponse(suporteService.atualizar(id, suporte, requestDto.getFkAluno())));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Integer id){
        suporteService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
