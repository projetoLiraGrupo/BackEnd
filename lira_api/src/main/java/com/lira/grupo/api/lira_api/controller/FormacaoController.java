package com.lira.grupo.api.lira_api.controller;

import com.lira.grupo.api.lira_api.entity.Formacao;
import com.lira.grupo.api.lira_api.mapper.FormacaoMapper;
import com.lira.grupo.api.lira_api.requestDto.FormacaoRequestDto;
import com.lira.grupo.api.lira_api.responseDto.FormacaoResponseDto;
import com.lira.grupo.api.lira_api.service.FormacaoService;
import io.swagger.v3.oas.annotations.media.*;
import io.swagger.v3.oas.annotations.responses.*;
import io.swagger.v3.oas.annotations.tags.*;
import io.swagger.v3.oas.annotations.*;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Formações", description = "Operações relacionadas a formação")
@RestController
@RequestMapping("/formacoes")
public class FormacaoController {

    private final FormacaoService formacaoService;

    public FormacaoController(FormacaoService formacaoService) {
        this.formacaoService = formacaoService;
    }

    @Operation(
            summary = "Busca a formação específica",
            description = "Busca uma formação pelo identificador informado"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Formação encontrada",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = FormacaoResponseDto.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Formação não encontrada",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                            {
                                                "status": 404,
                                                "error": "Not Found",
                                                "message": "Não existe formação com o identificador informado.",
                                                "path": "/formacoes/1",
                                                "details": [],
                                                "timestamp": "2026-12-01T17:55:16.7324897"
                                            }
                                            """
                            )
                    )
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<FormacaoResponseDto> listarPorId(
            @Parameter(description = "Identificador da formação", example = "1")
            @PathVariable Integer id){
        return ResponseEntity.status(200).body(FormacaoMapper.toResponse(formacaoService.listarPorId(id)));
    }

    @Operation(
            summary = "Cadastra uma nova formação",
            description = "Cadastra uma nova formação no sistema, a partir dos dados enviados e vinculada a um professor"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Formação cadastrada com sucesso",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = FormacaoResponseDto.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Dados inválidos ou corpo da requisição malformado",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                            {
                                                "status": 400,
                                                "error": "Bad Request",
                                                "message": "Corpo da requisição inválido ou malformado.",
                                                "path": "/formacoes",
                                                "details": [],
                                                "timestamp": "2026-12-01T17:55:16.7324897"
                                            }
                                            """
                            )
                    )
            )
    })
    @PostMapping
    public ResponseEntity<FormacaoResponseDto> cadastrar(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Objeto contendo os dados necessários para cadastrar a formação.",
                    required = true
            )
            @Valid @RequestBody FormacaoRequestDto requestDto){
        Formacao formacao = FormacaoMapper.toEntity(requestDto);
        return ResponseEntity.status(201).body(FormacaoMapper.toResponse(formacaoService.cadastrar(formacao, requestDto.getFkProfessor())));
    }

    @Operation(
            summary = "Atualiza formação",
            description = "Atualiza as informações da formação especificada"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Formação atualizada com sucesso",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = FormacaoResponseDto.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Dados inválidos ou corpo da requisição malformado",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                            {
                                                "status": 400,
                                                "error": "Bad Request",
                                                "message": "Corpo da requisição inválido ou malformado.",
                                                "path": "/formacoes/1",
                                                "details": [],
                                                "timestamp": "2026-12-01T17:55:16.7324897"
                                            }
                                            """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Formação não encontrada",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                            {
                                                "status": 404,
                                                "error": "Not Found",
                                                "message": "Não existe formação com o identificador informado.",
                                                "path": "/formacoes/1",
                                                "details": [],
                                                "timestamp": "2026-12-01T17:55:16.7324897"
                                            }
                                            """
                            )
                    )
            )
    })
    @PutMapping("/{id}")
    public ResponseEntity<FormacaoResponseDto> atualizar(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Objeto contendo os dados necessários para atualização da formação.",
                    required = true
            )
            @Valid @RequestBody FormacaoRequestDto requestDto,
            @Parameter(description = "Identificador da formação", example = "1")
            @PathVariable Integer id){
        Formacao formacao = FormacaoMapper.toEntity(requestDto);
        return ResponseEntity.status(200).body(FormacaoMapper.toResponse(formacaoService.atualizar(id, formacao, requestDto.getFkProfessor())));
    }


}
