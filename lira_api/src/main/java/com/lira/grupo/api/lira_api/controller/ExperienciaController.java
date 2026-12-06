package com.lira.grupo.api.lira_api.controller;

import com.lira.grupo.api.lira_api.entity.Experiencia;
import com.lira.grupo.api.lira_api.mapper.ExperienciaMapper;
import com.lira.grupo.api.lira_api.requestDto.ExperienciaRequestDto;
import com.lira.grupo.api.lira_api.responseDto.ExperienciaResponseDto;
import com.lira.grupo.api.lira_api.service.ExperienciaService;
import io.swagger.v3.oas.annotations.media.*;
import io.swagger.v3.oas.annotations.responses.*;
import io.swagger.v3.oas.annotations.tags.*;
import io.swagger.v3.oas.annotations.*;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Experiências", description = "Operações relacionadas a experiência")
@RestController
@RequestMapping("/experiencias")
public class ExperienciaController {

    private final ExperienciaService experienciaService;

    public ExperienciaController(ExperienciaService experienciaService) {
        this.experienciaService = experienciaService;
    }

    @Operation(
            summary = "Busca a experiência específica",
            description = "Busca uma experiência pelo identificador informado"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Experiência encontrada",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ExperienciaResponseDto.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Experiência não encontrada",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                            {
                                                "status": 404,
                                                "error": "Not Found",
                                                "message": "Não existe experiência com o identificador informado.",
                                                "path": "/experiencias/1",
                                                "details": [],
                                                "timestamp": "2026-12-01T17:55:16.7324897"
                                            }
                                            """
                            )
                    )
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<ExperienciaResponseDto> listarPorId(
            @Parameter(description = "Identificador da experiência", example = "1")
            @PathVariable Integer id){
        return ResponseEntity.status(200).body(ExperienciaMapper.toResponse(experienciaService.listarPorId(id)));
    }

    @Operation(
            summary = "Cadastra uma nova experiência",
            description = "Cadastra uma nova experiência no sistema, a partir dos dados enviados e vinculada a um professor"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Experiência cadastrada com sucesso",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ExperienciaResponseDto.class)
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
                                                "path": "/experiencias",
                                                "details": [],
                                                "timestamp": "2026-12-01T17:55:16.7324897"
                                            }
                                            """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Professor informado não encontrado",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                            {
                                                "status": 404,
                                                "error": "Not Found",
                                                "message": "Não existe professor com o identificador informado.",
                                                "path": "/experiencias",
                                                "details": [],
                                                "timestamp": "2026-12-01T17:55:16.7324897"
                                            }
                                            """
                            )
                    )
            )
    })
    @PostMapping
    public ResponseEntity<ExperienciaResponseDto> cadastrar(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Objeto contendo os dados necessários para cadastrar a experiência.",
                    required = true
            )
            @Valid @RequestBody ExperienciaRequestDto requestDto){
        Experiencia experiencia = ExperienciaMapper.toEntity(requestDto);
        return ResponseEntity.status(200).body(ExperienciaMapper.toResponse(experienciaService.cadastrar(experiencia, requestDto.getFkProfessor())));
    }

    @Operation(
            summary = "Atualiza experiência",
            description = "Atualiza as informações da experiência especificada"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Experiência atualizada com sucesso",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ExperienciaResponseDto.class)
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
                                                "path": "/experiencias/1",
                                                "details": [],
                                                "timestamp": "2026-12-01T17:55:16.7324897"
                                            }
                                            """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Experiência ou professor informado não encontrado",
                    content = @Content(
                            mediaType = "application/json",
                            examples = {
                                    @ExampleObject(
                                            name = "Experiência não encontrada",
                                            value = """
                                                    {
                                                        "status": 404,
                                                        "error": "Not Found",
                                                        "message": "Não existe experiência com o identificador informado.",
                                                        "path": "/experiencias/1",
                                                        "details": [],
                                                        "timestamp": "2026-12-01T17:55:16.7324897"
                                                    }
                                                    """
                                    ),
                                    @ExampleObject(
                                            name = "Professor não encontrado",
                                            value = """
                                                    {
                                                        "status": 404,
                                                        "error": "Not Found",
                                                        "message": "Não existe professor com o identificador informado.",
                                                        "path": "/experiencias/1",
                                                        "details": [],
                                                        "timestamp": "2026-12-01T17:55:16.7324897"
                                                    }
                                                    """
                                    )
                            }
                    )
            )
    })
    @PutMapping("/{id}")
    public ResponseEntity<ExperienciaResponseDto> atualizar(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Objeto contendo os dados necessários para atualização da experiência.",
                    required = true
            )
            @Valid @RequestBody ExperienciaRequestDto requestDto,
            @Parameter(description = "Identificador da experiência", example = "1")
            @PathVariable Integer id){
        Experiencia experiencia = ExperienciaMapper.toEntity(requestDto);
        return ResponseEntity.status(200).body(ExperienciaMapper.toResponse(experienciaService.atualizar(id, experiencia, requestDto.getFkProfessor())));
    }
}
