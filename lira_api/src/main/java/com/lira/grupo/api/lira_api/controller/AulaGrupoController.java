package com.lira.grupo.api.lira_api.controller;

import com.lira.grupo.api.lira_api.entity.AulaGrupo;
import com.lira.grupo.api.lira_api.mapper.AulaGrupoMapper;
import com.lira.grupo.api.lira_api.requestDto.AulaGrupoRequestDto;
import com.lira.grupo.api.lira_api.responseDto.AulaGrupoResponseDto;
import com.lira.grupo.api.lira_api.service.AulaGrupoService;
import io.swagger.v3.oas.annotations.media.*;
import io.swagger.v3.oas.annotations.responses.*;
import io.swagger.v3.oas.annotations.tags.*;
import io.swagger.v3.oas.annotations.*;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Tag(name = "Aulas em Grupo", description = "Operações relacionadas a aula em grupo")
@RestController
@RequestMapping("/aulasGrupo")
public class AulaGrupoController {
    private final AulaGrupoService aulaGrupoService;

    public AulaGrupoController(AulaGrupoService aulaGrupoService) {
        this.aulaGrupoService = aulaGrupoService;
    }

    @Operation(
            summary = "Cadastra uma nova aula em grupo",
            description = "Cadastra uma nova aula em grupo no sistema, a partir dos dados enviados"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Aula em grupo cadastrada com sucesso",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = AulaGrupoResponseDto.class)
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
                                                "path": "/aulasGrupo",
                                                "details": [],
                                                "timestamp": "2026-12-01T17:55:16.7324897"
                                            }
                                            """
                            )
                    )
            )
    })
    @PostMapping
    public ResponseEntity<AulaGrupoResponseDto> cadastrar(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Objeto contendo os dados necessários para cadastrar a aula em grupo.",
                    required = true
            )
            @RequestBody @Valid AulaGrupoRequestDto requestDto){

        AulaGrupo aulaGrupo = AulaGrupoMapper.toEntity(requestDto);
        return ResponseEntity.status(201).body(
                AulaGrupoMapper.toResponse(aulaGrupoService.cadastrar(aulaGrupo)));
    }

    @Operation(
            summary = "Atualiza aula em grupo",
            description = "Atualiza as informações da aula em grupo especificada"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Aula em grupo atualizada com sucesso",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = AulaGrupoResponseDto.class)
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
                                                "path": "/aulasGrupo/1",
                                                "details": [],
                                                "timestamp": "2026-12-01T17:55:16.7324897"
                                            }
                                            """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Aula em grupo não encontrada",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                            {
                                                "status": 404,
                                                "error": "Not Found",
                                                "message": "Não existe aula em grupo com o identificador informado.",
                                                "path": "/aulasGrupo/1",
                                                "details": [],
                                                "timestamp": "2026-12-01T17:55:16.7324897"
                                            }
                                            """
                            )
                    )
            )
    })
    @PutMapping("/{id}")
    public ResponseEntity<AulaGrupoResponseDto> atualizar(
            @Parameter(description = "Identificador da aula em grupo", example = "1")
            @PathVariable Integer id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Objeto contendo os dados necessários para atualização da aula em grupo.",
                    required = true
            )
            @RequestBody @Valid AulaGrupoRequestDto requestDto
    ) {
        AulaGrupo aulaGrupo = AulaGrupoMapper.toEntity(requestDto);
        return ResponseEntity.status(200).body(
                AulaGrupoMapper.toResponse(aulaGrupoService.atualizar(aulaGrupo, id)));
    }

    @Operation(
            summary = "Busca as aulas em grupo previstas",
            description = "Busca todas as aulas em grupo futuras cadastradas no sistema"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Aulas em grupo previstas encontradas",
                    content = @Content(
                            mediaType = "application/json",
                            array = @ArraySchema(
                                    schema = @Schema(implementation = AulaGrupoResponseDto.class)
                            )
                    )
            )
    })
    @GetMapping("/previstas")
    public ResponseEntity<List<AulaGrupoResponseDto>> buscaAulaGrupoFuturo(){
        return ResponseEntity.status(200).body(
                AulaGrupoMapper.toResponse(aulaGrupoService.buscarTodasAulasGrupoFuturo()));
    }


    @Operation(
            summary = "Busca as aulas em grupo passadas",
            description = "Busca todas as aulas em grupo já realizadas cadastradas no sistema"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Aulas em grupo passadas encontradas",
                    content = @Content(
                            mediaType = "application/json",
                            array = @ArraySchema(
                                    schema = @Schema(implementation = AulaGrupoResponseDto.class)
                            )
                    )
            )
    })
    @GetMapping("/passado")
    public ResponseEntity<List<AulaGrupoResponseDto>> buscaAulaGrupoPassado(){
        return ResponseEntity.status(200).body(
                AulaGrupoMapper.toResponse(aulaGrupoService.buscarTodasAulasGrupoPassado()));
    }


    @Operation(
            summary = "Busca todas as aulas em grupo",
            description = "Busca todas as aulas em grupo cadastradas no sistema"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Aulas em grupo encontradas",
                    content = @Content(
                            mediaType = "application/json",
                            array = @ArraySchema(
                                    schema = @Schema(implementation = AulaGrupoResponseDto.class)
                            )
                    )
            )
    })
    @GetMapping()
    public ResponseEntity<List<AulaGrupoResponseDto>> buscaAula(){
        return ResponseEntity.status(200).body(
                AulaGrupoMapper.toResponse(aulaGrupoService.buscarTodasAulasGrupo()));
    }


    @Operation(
            summary = "Busca a aula em grupo específica",
            description = "Busca uma aula em grupo pelo identificador informado"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Aula em grupo encontrada",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = AulaGrupoResponseDto.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Aula em grupo não encontrada",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                            {
                                                "status": 404,
                                                "error": "Not Found",
                                                "message": "Não existe aula em grupo com o identificador informado.",
                                                "path": "/aulasGrupo/1",
                                                "details": [],
                                                "timestamp": "2026-12-01T17:55:16.7324897"
                                            }
                                            """
                            )
                    )
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<AulaGrupoResponseDto> buscaAulaPorId(
            @Parameter(description = "Identificador da aula em grupo", example = "1")
            @PathVariable Integer id
    ){
        return ResponseEntity.status(200).body(
                AulaGrupoMapper.toResponse(aulaGrupoService.buscaAulaGrupoPorId(id)));
    }

    @Operation(
            summary = "Deleta uma aula em grupo",
            description = "Deleta a aula em grupo especificada pelo identificador"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Aula em grupo deletada com sucesso",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Aula em grupo não encontrada",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                            {
                                                "status": 404,
                                                "error": "Not Found",
                                                "message": "Não existe aula em grupo com o identificador informado.",
                                                "path": "/aulasGrupo/1",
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
            @Parameter(description = "Identificador da aula em grupo", example = "1")
            @PathVariable Integer id
    ){
        aulaGrupoService.deletar(id);
        return ResponseEntity.status(204).build();
    }
}
