package com.lira.grupo.api.lira_api.controller;

import com.lira.grupo.api.lira_api.entity.Instrumento;
import com.lira.grupo.api.lira_api.mapper.InstrumentoMapper;
import com.lira.grupo.api.lira_api.requestDto.InstrumentoRequestDto;
import com.lira.grupo.api.lira_api.responseDto.InstrumentoResponseDto;
import com.lira.grupo.api.lira_api.service.InstrumentoService;
import io.swagger.v3.oas.annotations.media.*;
import io.swagger.v3.oas.annotations.responses.*;
import io.swagger.v3.oas.annotations.tags.*;
import io.swagger.v3.oas.annotations.*;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Instrumentos", description = "Operações relacionadas a instrumento")
@RestController
@RequestMapping("/instrumentos")
public class InstrumentoController {

    private final InstrumentoService instrumentoService;

    public InstrumentoController(InstrumentoService instrumentoService) {
        this.instrumentoService = instrumentoService;
    }

    @Operation(
            summary = "Busca todos os instrumentos",
            description = "Busca todos os instrumentos cadastrados no sistema"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Instrumentos encontrados",
                    content = @Content(
                            mediaType = "application/json",
                            array = @ArraySchema(
                                    schema = @Schema(implementation = InstrumentoResponseDto.class)
                            )
                    )
            )
    })
    @GetMapping
    public ResponseEntity<List<InstrumentoResponseDto>> listar(){
        return ResponseEntity.status(200).body(InstrumentoMapper.toResponse(instrumentoService.listar()));
    }

    @Operation(
            summary = "Busca o instrumento específico",
            description = "Busca um instrumento pelo identificador informado"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Instrumento encontrado",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = InstrumentoResponseDto.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Instrumento não encontrado",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                            {
                                                "status": 404,
                                                "error": "Not Found",
                                                "message": "Não existe instrumento com o identificador informado.",
                                                "path": "/instrumentos/1",
                                                "details": [],
                                                "timestamp": "2026-12-01T17:55:16.7324897"
                                            }
                                            """
                            )
                    )
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<InstrumentoResponseDto> listarPorId(
            @Parameter(description = "Identificador do instrumento", example = "1")
            @PathVariable Integer id){
        return ResponseEntity.status(200).body(InstrumentoMapper.toResponse(instrumentoService.listarPorId(id)));
    }

    @Operation(
            summary = "Cadastra um novo instrumento",
            description = "Cadastra um novo instrumento no sistema, a partir dos dados enviados"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Instrumento cadastrado com sucesso",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = InstrumentoResponseDto.class)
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
                                                "path": "/instrumentos",
                                                "details": [],
                                                "timestamp": "2026-12-01T17:55:16.7324897"
                                            }
                                            """
                            )
                    )
            )
    })
    @PostMapping
    public ResponseEntity<InstrumentoResponseDto> cadastrar(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Objeto contendo os dados necessários para cadastrar o instrumento.",
                    required = true
            )
            @Valid @RequestBody InstrumentoRequestDto requestDto){
        Instrumento instrumento = InstrumentoMapper.toEntity(requestDto);
        return ResponseEntity.status(201).body(
                InstrumentoMapper.toResponse(instrumentoService.cadastrar(instrumento)));
    }

    @Operation(
            summary = "Atualiza instrumento",
            description = "Atualiza as informações do instrumento especificado"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Instrumento atualizado com sucesso",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = InstrumentoResponseDto.class)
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
                                                "path": "/instrumentos/1",
                                                "details": [],
                                                "timestamp": "2026-12-01T17:55:16.7324897"
                                            }
                                            """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Instrumento não encontrado",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                            {
                                                "status": 404,
                                                "error": "Not Found",
                                                "message": "Não existe instrumento com o identificador informado.",
                                                "path": "/instrumentos/1",
                                                "details": [],
                                                "timestamp": "2026-12-01T17:55:16.7324897"
                                            }
                                            """
                            )
                    )
            )
    })
    @PutMapping("/{id}")
    public ResponseEntity<InstrumentoResponseDto> atualizar(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Objeto contendo os dados necessários para atualização do instrumento.",
                    required = true
            )
            @Valid @RequestBody InstrumentoRequestDto requestDto,
            @Parameter(description = "Identificador do instrumento", example = "1")
            @PathVariable Integer id){
        Instrumento instrumento = InstrumentoMapper.toEntity(requestDto);
        return ResponseEntity.status(200).body(InstrumentoMapper.toResponse(instrumentoService.atualizar(id, instrumento)));
    }

    @Operation(
            summary = "Deleta um instrumento",
            description = "Deleta o instrumento especificado pelo identificador"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Instrumento deletado com sucesso",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Instrumento não encontrado",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                            {
                                                "status": 404,
                                                "error": "Not Found",
                                                "message": "Não existe instrumento com o identificador informado.",
                                                "path": "/instrumentos/1",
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
            @Parameter(description = "Identificador do instrumento", example = "1")
            @PathVariable Integer id){
        instrumentoService.deletar(id);
        return ResponseEntity.noContent().build();
    }

}
