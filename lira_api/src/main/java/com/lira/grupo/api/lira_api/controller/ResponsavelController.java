package com.lira.grupo.api.lira_api.controller;

import com.lira.grupo.api.lira_api.entity.Responsavel;
import com.lira.grupo.api.lira_api.mapper.ResponsavelMapper;
import com.lira.grupo.api.lira_api.requestDto.ResponsavelRequestDto;
import com.lira.grupo.api.lira_api.responseDto.ResponsavelResponseDto;
import com.lira.grupo.api.lira_api.service.ResponsavelService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/responsaveis")
public class ResponsavelController {

    private final ResponsavelService responsavelService;

    public ResponsavelController(ResponsavelService responsavelService) {
        this.responsavelService = responsavelService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponsavelResponseDto> buscarPorId(@PathVariable Integer id){
        return ResponseEntity.status(200).body(ResponsavelMapper.toResponse(responsavelService.buscarPorId(id)));
    }

    @PostMapping
    public ResponseEntity<ResponsavelResponseDto> cadastrar(@Valid @RequestBody ResponsavelRequestDto responsavelParaCriar){
        Responsavel responsavel = ResponsavelMapper.toEntity(responsavelParaCriar);
        return ResponseEntity.status(201).body(ResponsavelMapper.toResponse(responsavelService.cadastrar(responsavel)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponsavelResponseDto> atualizar(
            @Valid @RequestBody ResponsavelRequestDto responsavelParaAtualizar, @PathVariable Integer id){

        Responsavel responsavel = ResponsavelMapper.toEntity(responsavelParaAtualizar);
        return ResponseEntity.status(200).body(ResponsavelMapper.toResponse(responsavelService.atualizar(id, responsavel)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Integer id){
        responsavelService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
