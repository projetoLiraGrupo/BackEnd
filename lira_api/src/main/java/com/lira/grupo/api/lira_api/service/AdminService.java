package com.lira.grupo.api.lira_api.service;

import com.lira.grupo.api.lira_api.entity.Admin;
import com.lira.grupo.api.lira_api.exception.ResourceNotFoundException;
import com.lira.grupo.api.lira_api.repository.AdminRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {

    private final AdminRepository adminRepository;

    public AdminService(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    public List<Admin> listar(){
        return adminRepository.findAll();
    }

    public Admin listarPorId(Integer id){
        return adminRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Administrador", id));
    }

    public Admin cadastrar(Admin admin){
        return adminRepository.save(admin);
    }

    public Admin atualizar(Integer id, Admin admin){
        if (!adminRepository.existsById(id)){
            throw new ResourceNotFoundException("Administrador", id);
        }

        admin.setIdAdmin(id);
        return adminRepository.save(admin);
    }

    public void deletar(Integer id){
        if (!adminRepository.existsById(id)){
            throw new ResourceNotFoundException("Administrador", id);
        }

        adminRepository.deleteById(id);
    }
}
