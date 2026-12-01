package com.lira.grupo.api.lira_api.controller;

import com.lira.grupo.api.lira_api.entity.Admin;
import com.lira.grupo.api.lira_api.mapper.AdminMapper;
import com.lira.grupo.api.lira_api.requestDto.AdminRequestDto;
import com.lira.grupo.api.lira_api.responseDto.AdminResponseDto;
import com.lira.grupo.api.lira_api.service.AdminService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admins")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping
    public ResponseEntity<List<AdminResponseDto>> listar(){
        return ResponseEntity.status(200).body(AdminMapper.toResponse(adminService.listar()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AdminResponseDto> listarPorId(@PathVariable Integer id){
        return ResponseEntity.status(200).body(AdminMapper.toResponse(adminService.listarPorId(id)));
    }

    @PostMapping
    public ResponseEntity<AdminResponseDto> cadastrar(@Valid @RequestBody AdminRequestDto requestDto){
        Admin admin = AdminMapper.toEntity(requestDto);
        return ResponseEntity.status(201).body(AdminMapper.toResponse(adminService.cadastrar(admin, requestDto.getFkEndereco())));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AdminResponseDto> atualizar(
            @Valid @RequestBody AdminRequestDto requestDto, @PathVariable Integer id){
        Admin admin = AdminMapper.toEntity(requestDto);
        return ResponseEntity.status(200).body(AdminMapper.toResponse(adminService.atualizar(id, admin, requestDto.getFkEndereco())));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Integer id){
        adminService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
