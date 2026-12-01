package com.lira.grupo.api.lira_api.controller;

import com.lira.grupo.api.lira_api.entity.Professor;
import com.lira.grupo.api.lira_api.mapper.FormacaoMapper;
import com.lira.grupo.api.lira_api.mapper.ProfessorMapper;
import com.lira.grupo.api.lira_api.requestDto.ProfessorRequestDto;
import com.lira.grupo.api.lira_api.responseDto.FormacaoResponseDto;
import com.lira.grupo.api.lira_api.responseDto.ProfessorResponseDto;
import com.lira.grupo.api.lira_api.service.ProfessorService;
import io.swagger.v3.oas.annotations.media.*;
import io.swagger.v3.oas.annotations.responses.*;
import io.swagger.v3.oas.annotations.tags.*;
import io.swagger.v3.oas.annotations.*;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Tag(name = "Professores", description = "Operações relacionadas a professor")
@RestController
@RequestMapping("/professores")
public class ProfessorController {

    private final ProfessorService professorService;

    public ProfessorController(ProfessorService professorService) {
        this.professorService = professorService;
    }

    @Operation(
            summary = "Busca todos os professores",
            description = "Busca todos os professores cadastrados no sistema"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Professores encontrados",
                    content = @Content(
                            mediaType = "application/json",
                            array = @ArraySchema(
                                    schema = @Schema(implementation = ProfessorResponseDto.class)
                            )
                    )
            )
    })
    @GetMapping
    public ResponseEntity<List<ProfessorResponseDto>> listar(){
        List<Professor> professores = professorService.listar();
        return ResponseEntity.status(200).body(ProfessorMapper.toResponse(professores));
    }

    @Operation(
            summary = "Busca o professor específico",
            description = "Busca um professor pelo identificador informado"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Professor encontrado",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ProfessorResponseDto.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Professor não encontrado",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                            {
                                                "status": 404,
                                                "error": "Not Found",
                                                "message": "Não existe professor com o identificador informado.",
                                                "path": "/professores/1",
                                                "details": [],
                                                "timestamp": "2026-12-01T17:55:16.7324897"
                                            }
                                            """
                            )
                    )
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<ProfessorResponseDto> listarPorId(
            @Parameter(description = "Identificador do professor", example = "1")
            @PathVariable Integer id){
        Professor professor = professorService.listarPorId(id);
        return ResponseEntity.status(200).body(ProfessorMapper.toResponse(professor));
    }

    @Operation(
            summary = "Cadastra um novo professor",
            description = "Cadastra um novo professor no sistema, a partir dos dados enviados e vinculado a um endereço"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Professor cadastrado com sucesso",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ProfessorResponseDto.class)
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
                                                "path": "/professores",
                                                "details": [],
                                                "timestamp": "2026-12-01T17:55:16.7324897"
                                            }
                                            """
                            )
                    )
            )
    })
    @PostMapping
    public ResponseEntity<ProfessorResponseDto> cadastrar(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Objeto contendo os dados necessários para cadastrar o professor.",
                    required = true
            )
            @Valid @RequestBody ProfessorRequestDto professorParaCadastrar){
        Professor professor = ProfessorMapper.toEntity(professorParaCadastrar);
        return ResponseEntity.status(201).body(ProfessorMapper.toResponse(professorService.cadastrar(professor, professorParaCadastrar.getFkEndereco())));
    }

    @Operation(
            summary = "Atualiza professor",
            description = "Atualiza as informações do professor especificado"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Professor atualizado com sucesso",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ProfessorResponseDto.class)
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
                                                "path": "/professores/1",
                                                "details": [],
                                                "timestamp": "2026-12-01T17:55:16.7324897"
                                            }
                                            """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Professor não encontrado",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                            {
                                                "status": 404,
                                                "error": "Not Found",
                                                "message": "Não existe professor com o identificador informado.",
                                                "path": "/professores/1",
                                                "details": [],
                                                "timestamp": "2026-12-01T17:55:16.7324897"
                                            }
                                            """
                            )
                    )
            )
    })
    @PutMapping("/{id}")
    public ResponseEntity<ProfessorResponseDto> atualizar(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Objeto contendo os dados necessários para atualização do professor.",
                    required = true
            )
            @Valid @RequestBody ProfessorRequestDto professorParaAtualizar,
            @Parameter(description = "Identificador do professor", example = "1")
            @PathVariable Integer id){
        Professor professor = ProfessorMapper.toEntity(professorParaAtualizar);
        return ResponseEntity.status(200).body(ProfessorMapper.toResponse(professorService.atualizar(id, professor, professorParaAtualizar.getFkEndereco())));
    }

    @Operation(
            summary = "Deleta um professor",
            description = "Deleta o professor especificado pelo identificador"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Professor deletado com sucesso",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Professor não encontrado",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = """
                                            {
                                                "status": 404,
                                                "error": "Not Found",
                                                "message": "Não existe professor com o identificador informado.",
                                                "path": "/professores/1",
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
            @Parameter(description = "Identificador do professor", example = "1")
            @PathVariable Integer id){
        professorService.deletar(id);
        return ResponseEntity.noContent().build();
    }

//    @GetMapping()
//    public ResponseEntity<List<ProfessorResponseDto>> buscarPorFormacaoParametrizada(
//            @RequestParam(required = false) String curso,
//            @RequestParam(required = false) String instituicao,
//            @RequestParam(required = false) String grau,
//            @RequestParam(required = false)
//            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dtTermino
//    ){
//        List<Professor> professores = professorService.buscarPorFormacao(curso, instituicao, grau, dtTermino);
//        return ResponseEntity.status(200).body(ProfessorMapper.toResponse(professores));
//    }

}
