package com.lira.grupo.api.lira_api.service;

import com.lira.grupo.api.lira_api.entity.Admin;
import com.lira.grupo.api.lira_api.entity.Endereco;
import com.lira.grupo.api.lira_api.exception.ConflictException;
import com.lira.grupo.api.lira_api.exception.ResourceNotFoundException;
import com.lira.grupo.api.lira_api.repository.AdminRepository;
import com.lira.grupo.api.lira_api.repository.EnderecoRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.Optional;

@Service
public class AdminService {

    private final AdminRepository adminRepository;
    private final EnderecoRepository enderecoRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminService(
            AdminRepository adminRepository,
            EnderecoRepository enderecoRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.adminRepository = adminRepository;
        this.enderecoRepository = enderecoRepository;
        this.passwordEncoder = passwordEncoder;
    }


    public List<Admin> listar(){
        return adminRepository.findAll();
    }

    public Admin listarPorId(Integer id){
        return adminRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Administrador", id));
    }

    public Admin cadastrar(Admin admin, Integer fkEndereco){
        admin.setAdminEmail(normalizarEmail(admin.getAdminEmail()));
        if(adminRepository.existsByAdminEmailIgnoreCase(admin.getAdminEmail())){
            throw new ConflictException("Já existe um administrador com esse email");
        }
        admin.setAdminSenha(passwordEncoder.encode(admin.getAdminSenha()));
        admin.setFkEndereco(buscaEndereco(fkEndereco));
        return adminRepository.save(admin);
    }

    public Admin atualizar(Integer id, Admin admin, Integer fkEndereco){
        if (!adminRepository.existsById(id)){
            throw new ResourceNotFoundException("Administrador", id);
        }
        admin.setAdminEmail(normalizarEmail(admin.getAdminEmail()));
        if(adminRepository.existsByAdminEmailIgnoreCaseAndIdAdminNot(admin.getAdminEmail(), id)){
            throw new ConflictException("Já existe um administrador com esse email");
        }
        admin.setIdAdmin(id);
        admin.setAdminSenha(passwordEncoder.encode(admin.getAdminSenha()));
        admin.setFkEndereco(buscaEndereco(fkEndereco));
        return adminRepository.save(admin);
    }

    public void deletar(Integer id){
        if (!adminRepository.existsById(id)){
            throw new ResourceNotFoundException("Administrador", id);
        }

        adminRepository.deleteById(id);
    }


    public Endereco buscaEndereco(Integer fkEndereco){
        Optional<Endereco> endereco = enderecoRepository.findById(fkEndereco);
        if(endereco.isEmpty()){
            throw new ResourceNotFoundException("Endereco", fkEndereco);
        }
        return endereco.get();
    }

    private String normalizarEmail(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }

}
