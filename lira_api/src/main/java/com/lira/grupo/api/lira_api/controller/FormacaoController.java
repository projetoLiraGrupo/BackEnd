package com.lira.grupo.api.lira_api.controller;

import com.lira.grupo.api.lira_api.entity.Formacao;
import com.lira.grupo.api.lira_api.mapper.FormacaoMapper;
import com.lira.grupo.api.lira_api.requestDto.FormacaoRequestDto;
import com.lira.grupo.api.lira_api.responseDto.FormacaoResponseDto;
import com.lira.grupo.api.lira_api.service.FormacaoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/formacoes")
public class FormacaoController {

    private final FormacaoService formacaoService;

    public FormacaoController(FormacaoService formacaoService) {
        this.formacaoService = formacaoService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<FormacaoResponseDto> listarPorId(@PathVariable Integer id){
        return ResponseEntity.status(200).body(FormacaoMapper.toResponse(formacaoService.listarPorId(id)));
    }

    @PostMapping
    public ResponseEntity<FormacaoResponseDto> cadastrar(@Valid @RequestBody FormacaoRequestDto requestDto){
        Formacao formacao = FormacaoMapper.toEntity(requestDto);
        return ResponseEntity.status(200).body(FormacaoMapper.toResponse(formacaoService.cadastrar(formacao)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FormacaoResponseDto> atualizar(
            @Valid @RequestBody FormacaoRequestDto requestDto, @PathVariable Integer id){
        Formacao formacao = FormacaoMapper.toEntity(requestDto);
        return ResponseEntity.status(200).body(FormacaoMapper.toResponse(formacaoService.atualizar(id, formacao)));
    }


}
