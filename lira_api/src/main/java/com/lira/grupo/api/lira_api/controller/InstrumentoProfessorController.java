package com.lira.grupo.api.lira_api.controller;


import com.lira.grupo.api.lira_api.entity.InstrumentoProfessor;
import com.lira.grupo.api.lira_api.mapper.InstrumentoProfessorMapper;
import com.lira.grupo.api.lira_api.requestDto.InstrumentoProfessorRequestDto;
import com.lira.grupo.api.lira_api.responseDto.InstrumentoProfessorResponseDto;
import com.lira.grupo.api.lira_api.service.InstrumentoProfessorService;
import io.swagger.v3.oas.annotations.media.*;
import io.swagger.v3.oas.annotations.responses.*;
import io.swagger.v3.oas.annotations.tags.*;
import io.swagger.v3.oas.annotations.*;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Instrumentos dos Professores", description = "Operações relacionadas ao vínculo entre instrumento e professor")
@RestController
@RequestMapping("/intrumentosProfessor")
public class InstrumentoProfessorController {

    private final InstrumentoProfessorService instrumentoProfessorService;

    public InstrumentoProfessorController(InstrumentoProfessorService instrumentoProfessorService) {
        this.instrumentoProfessorService = instrumentoProfessorService;
    }

    @Operation(
            summary = "Cadastra um novo vínculo entre instrumento e professor",
            description = "Vincula um instrumento a um professor no sistema, a partir dos dados enviados"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Vínculo cadastrado com sucesso",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = InstrumentoProfessorResponseDto.class)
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
                                                "path": "/intrumentosProfessor",
                                                "details": [],
                                                "timestamp": "2026-12-01T17:55:16.7324897"
                                            }
                                            """
                            )
                    )
            )
    })
    @PostMapping
    public ResponseEntity<InstrumentoProfessorResponseDto> cadastrar(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Objeto contendo os dados necessários para vincular o instrumento ao professor.",
                    required = true
            )
            @RequestBody @Valid InstrumentoProfessorRequestDto request
    ){
        InstrumentoProfessor instrumentoProfessor = InstrumentoProfessorMapper.toEntity(request);
        InstrumentoProfessor response = instrumentoProfessorService
                .cadastrar(instrumentoProfessor, request.getFkProfessor(), request.getFkInstrumento());
        return ResponseEntity.status(201).body(InstrumentoProfessorMapper.toResponse(response));
    }

    @Operation(
            summary = "Atualiza vínculo entre instrumento e professor",
            description = "Atualiza as informações do vínculo entre instrumento e professor especificado"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Vínculo atualizado com sucesso",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = InstrumentoProfessorResponseDto.class)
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
                                                "path": "/intrumentosProfessor/1",
                                                "details": [],
                                                "timestamp": "2026-12-01T17:55:16.7324897"
                                            }
                                            """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Vínculo não encontrado",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                            {
                                                "status": 404,
                                                "error": "Not Found",
                                                "message": "Não existe vínculo entre instrumento e professor com o identificador informado.",
                                                "path": "/intrumentosProfessor/1",
                                                "details": [],
                                                "timestamp": "2026-12-01T17:55:16.7324897"
                                            }
                                            """
                            )
                    )
            )
    })
    @PutMapping("/{id}")
    public ResponseEntity<InstrumentoProfessorResponseDto> atualizar(
            @Parameter(description = "Identificador do vínculo entre instrumento e professor", example = "1")
            @PathVariable Integer id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Objeto contendo os dados necessários para atualização do vínculo entre instrumento e professor.",
                    required = true
            )
            @RequestBody @Valid InstrumentoProfessorRequestDto request
    ){
        InstrumentoProfessor response = instrumentoProfessorService
                .atualizar(id, request.getFkProfessor(), request.getFkInstrumento());
        return ResponseEntity.status(200).body(InstrumentoProfessorMapper.toResponse(response));
    }

    @Operation(
            summary = "Busca todos os vínculos entre instrumentos e professores",
            description = "Busca todos os vínculos entre instrumentos e professores cadastrados no sistema"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Vínculos encontrados",
                    content = @Content(
                            mediaType = "application/json",
                            array = @ArraySchema(
                                    schema = @Schema(implementation = InstrumentoProfessorResponseDto.class)
                            )
                    )
            )
    })
    @GetMapping
    public ResponseEntity<List<InstrumentoProfessorResponseDto>> listarTodos() {
        List<InstrumentoProfessor> response = instrumentoProfessorService.listarTodos();
        return ResponseEntity.status(200).body(InstrumentoProfessorMapper.toResponse(response));
    }

    @Operation(
            summary = "Busca o vínculo específico entre instrumento e professor",
            description = "Busca um vínculo entre instrumento e professor pelo identificador informado"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Vínculo encontrado",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = InstrumentoProfessorResponseDto.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Vínculo não encontrado",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                            {
                                                "status": 404,
                                                "error": "Not Found",
                                                "message": "Não existe vínculo entre instrumento e professor com o identificador informado.",
                                                "path": "/intrumentosProfessor/1",
                                                "details": [],
                                                "timestamp": "2026-12-01T17:55:16.7324897"
                                            }
                                            """
                            )
                    )
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<InstrumentoProfessorResponseDto> buscarPorId(
            @Parameter(description = "Identificador do vínculo entre instrumento e professor", example = "1")
            @PathVariable Integer id) {
        InstrumentoProfessor response = instrumentoProfessorService.buscarPorId(id);
        return ResponseEntity.status(200).body(InstrumentoProfessorMapper.toResponse(response));
    }

    @Operation(
            summary = "Deleta um vínculo entre instrumento e professor",
            description = "Deleta o vínculo entre instrumento e professor especificado pelo identificador"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Vínculo deletado com sucesso",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Vínculo não encontrado",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                            {
                                                "status": 404,
                                                "error": "Not Found",
                                                "message": "Não existe vínculo entre instrumento e professor com o identificador informado.",
                                                "path": "/intrumentosProfessor/1",
                                                "details": [],
                                                "timestamp": "2026-12-01T17:55:16.7324897"
                                            }
                                            """
                            )
                    )
            )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(
            @Parameter(description = "Identificador do vínculo entre instrumento e professor", example = "1")
            @PathVariable Integer id) {
        instrumentoProfessorService.deletar(id);
        return ResponseEntity.noContent().build();
    }

}
