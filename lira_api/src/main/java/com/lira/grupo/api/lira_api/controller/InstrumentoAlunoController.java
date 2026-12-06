package com.lira.grupo.api.lira_api.controller;

import com.lira.grupo.api.lira_api.entity.InstrumentoAluno;
import com.lira.grupo.api.lira_api.mapper.InstrumentoAlunoMapper;
import com.lira.grupo.api.lira_api.requestDto.InstrumentoAlunoRequestDto;
import com.lira.grupo.api.lira_api.responseDto.InstrumentoAlunoResponseDto;
import com.lira.grupo.api.lira_api.service.InstrumentoAlunoService;
import io.swagger.v3.oas.annotations.media.*;
import io.swagger.v3.oas.annotations.responses.*;
import io.swagger.v3.oas.annotations.tags.*;
import io.swagger.v3.oas.annotations.*;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Instrumentos dos Alunos", description = "Operações relacionadas ao vínculo entre instrumento e aluno")
@RestController
@RequestMapping("/intrumentosAlunos")
public class InstrumentoAlunoController {

    private final InstrumentoAlunoService instrumentoAlunoService;

    public InstrumentoAlunoController(InstrumentoAlunoService instrumentoAlunoService) {
        this.instrumentoAlunoService = instrumentoAlunoService;
    }

    @Operation(
            summary = "Busca todos os vínculos entre instrumentos e alunos",
            description = "Busca todos os vínculos entre instrumentos e alunos cadastrados no sistema"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Vínculos encontrados",
                    content = @Content(
                            mediaType = "application/json",
                            array = @ArraySchema(
                                    schema = @Schema(implementation = InstrumentoAlunoResponseDto.class)
                            )
                    )
            )
    })
    @GetMapping
    public ResponseEntity<List<InstrumentoAlunoResponseDto>> listar(){
        return ResponseEntity.status(200).body(InstrumentoAlunoMapper.toResponse(instrumentoAlunoService.listar()));
    }

    @Operation(
            summary = "Busca o vínculo específico entre instrumento e aluno",
            description = "Busca um vínculo entre instrumento e aluno pelo identificador informado"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Vínculo encontrado",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = InstrumentoAlunoResponseDto.class)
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
                                                "message": "Não existe vínculo entre instrumento e aluno com o identificador informado.",
                                                "path": "/intrumentosAlunos/1",
                                                "details": [],
                                                "timestamp": "2026-12-01T17:55:16.7324897"
                                            }
                                            """
                            )
                    )
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<InstrumentoAlunoResponseDto> listarPorId(
            @Parameter(description = "Identificador do vínculo entre instrumento e aluno", example = "1")
            @PathVariable Integer id){
        return ResponseEntity.status(200).body(InstrumentoAlunoMapper.toResponse(instrumentoAlunoService.listarPorId(id)));
    }

    @Operation(
            summary = "Cadastra um novo vínculo entre instrumento e aluno",
            description = "Vincula um instrumento a um aluno no sistema, a partir dos dados enviados"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Vínculo cadastrado com sucesso",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = InstrumentoAlunoResponseDto.class)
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
                                                "path": "/intrumentosAlunos",
                                                "details": [],
                                                "timestamp": "2026-12-01T17:55:16.7324897"
                                            }
                                            """
                            )
                    )
            )
    })
    @PostMapping
    public ResponseEntity<InstrumentoAlunoResponseDto> cadastrar(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Objeto contendo os dados necessários para vincular o instrumento ao aluno.",
                    required = true
            )
            @Valid @RequestBody InstrumentoAlunoRequestDto requestDto){
        InstrumentoAluno instrumentoAluno = InstrumentoAlunoMapper.toEntity(requestDto);
        return ResponseEntity.status(201).body(
                InstrumentoAlunoMapper.toResponse(instrumentoAlunoService.cadastrar(instrumentoAluno)));
    }

    @Operation(
            summary = "Atualiza vínculo entre instrumento e aluno",
            description = "Atualiza as informações do vínculo entre instrumento e aluno especificado"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Vínculo atualizado com sucesso",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = InstrumentoAlunoResponseDto.class)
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
                                                "path": "/intrumentosAlunos/1",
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
                                                "message": "Não existe vínculo entre instrumento e aluno com o identificador informado.",
                                                "path": "/intrumentosAlunos/1",
                                                "details": [],
                                                "timestamp": "2026-12-01T17:55:16.7324897"
                                            }
                                            """
                            )
                    )
            )
    })
    @PutMapping("/{id}")
    public ResponseEntity<InstrumentoAlunoResponseDto> atualizar(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Objeto contendo os dados necessários para atualização do vínculo entre instrumento e aluno.",
                    required = true
            )
            @Valid @RequestBody InstrumentoAlunoRequestDto requestDto,
            @Parameter(description = "Identificador do vínculo entre instrumento e aluno", example = "1")
            @PathVariable Integer id){
        InstrumentoAluno instrumentoAluno = InstrumentoAlunoMapper.toEntity(requestDto);
        return ResponseEntity.status(200).body(
                InstrumentoAlunoMapper.toResponse(instrumentoAlunoService.atualizar(id, instrumentoAluno)));
    }

    @Operation(
            summary = "Deleta um vínculo entre instrumento e aluno",
            description = "Deleta o vínculo entre instrumento e aluno especificado pelo identificador"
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
                                                "message": "Não existe vínculo entre instrumento e aluno com o identificador informado.",
                                                "path": "/intrumentosAlunos/1",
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
            @Parameter(description = "Identificador do vínculo entre instrumento e aluno", example = "1")
            @PathVariable Integer id){
        instrumentoAlunoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
