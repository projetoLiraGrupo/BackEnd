package com.lira.grupo.api.lira_api.controller;

import com.lira.grupo.api.lira_api.entity.Responsavel;
import com.lira.grupo.api.lira_api.mapper.ResponsavelMapper;
import com.lira.grupo.api.lira_api.requestDto.ResponsavelRequestDto;
import com.lira.grupo.api.lira_api.responseDto.ResponsavelResponseDto;
import com.lira.grupo.api.lira_api.service.ResponsavelService;
import io.swagger.v3.oas.annotations.media.*;
import io.swagger.v3.oas.annotations.responses.*;
import io.swagger.v3.oas.annotations.tags.*;
import io.swagger.v3.oas.annotations.*;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Responsáveis", description = "Operações relacionadas a responsável")
@RestController
@RequestMapping("/responsaveis")
public class ResponsavelController {

    private final ResponsavelService responsavelService;

    public ResponsavelController(ResponsavelService responsavelService) {
        this.responsavelService = responsavelService;
    }

    @Operation(
            summary = "Busca o responsável específico",
            description = "Busca um responsável pelo identificador informado"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Responsável encontrado",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ResponsavelResponseDto.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Responsável não encontrado",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                            {
                                                "status": 404,
                                                "error": "Not Found",
                                                "message": "Não existe responsável com o identificador informado.",
                                                "path": "/responsaveis/1",
                                                "details": [],
                                                "timestamp": "2026-12-01T17:55:16.7324897"
                                            }
                                            """
                            )
                    )
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<ResponsavelResponseDto> buscarPorId(
            @Parameter(description = "Identificador do responsável", example = "1")
            @PathVariable Integer id){
        return ResponseEntity.status(200).body(ResponsavelMapper.toResponse(responsavelService.buscarPorId(id)));
    }

    @Operation(
            summary = "Cadastra um novo responsável",
            description = "Cadastra um novo responsável no sistema, a partir dos dados enviados e vinculado a um endereço"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Responsável cadastrado com sucesso",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ResponsavelResponseDto.class)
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
                                                "path": "/responsaveis",
                                                "details": [],
                                                "timestamp": "2026-12-01T17:55:16.7324897"
                                            }
                                            """
                            )
                    )
            )
    })
    @PostMapping
    public ResponseEntity<ResponsavelResponseDto> cadastrar(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Objeto contendo os dados necessários para cadastrar o responsável.",
                    required = true
            )
            @Valid @RequestBody ResponsavelRequestDto responsavelParaCriar){
        Responsavel responsavel = ResponsavelMapper.toEntity(responsavelParaCriar);
        return ResponseEntity.status(201).body(ResponsavelMapper.toResponse(responsavelService.cadastrar(responsavel, responsavelParaCriar.getFkEndereco())));
    }

    @Operation(
            summary = "Atualiza responsável",
            description = "Atualiza as informações do responsável especificado"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Responsável atualizado com sucesso",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ResponsavelResponseDto.class)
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
                                                "path": "/responsaveis/1",
                                                "details": [],
                                                "timestamp": "2026-12-01T17:55:16.7324897"
                                            }
                                            """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Responsável não encontrado",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                            {
                                                "status": 404,
                                                "error": "Not Found",
                                                "message": "Não existe responsável com o identificador informado.",
                                                "path": "/responsaveis/1",
                                                "details": [],
                                                "timestamp": "2026-12-01T17:55:16.7324897"
                                            }
                                            """
                            )
                    )
            )
    })
    @PutMapping("/{id}")
    public ResponseEntity<ResponsavelResponseDto> atualizar(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Objeto contendo os dados necessários para atualização do responsável.",
                    required = true
            )
            @Valid @RequestBody ResponsavelRequestDto responsavelParaAtualizar,
            @Parameter(description = "Identificador do responsável", example = "1")
            @PathVariable Integer id){

        Responsavel responsavel = ResponsavelMapper.toEntity(responsavelParaAtualizar);
        return ResponseEntity.status(200).body(ResponsavelMapper.toResponse(responsavelService.atualizar(id, responsavel, responsavelParaAtualizar.getFkEndereco())));
    }

    @Operation(
            summary = "Deleta um responsável",
            description = "Deleta o responsável especificado pelo identificador"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Responsável deletado com sucesso",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Responsável não encontrado",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                            {
                                                "status": 404,
                                                "error": "Not Found",
                                                "message": "Não existe responsável com o identificador informado.",
                                                "path": "/responsaveis/1",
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
            @Parameter(description = "Identificador do responsável", example = "1")
            @PathVariable Integer id){
        responsavelService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
