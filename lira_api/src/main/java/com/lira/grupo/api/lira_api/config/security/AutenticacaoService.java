package com.lira.grupo.api.lira_api.config.security;

import com.lira.grupo.api.lira_api.repository.AdminRepository;
import com.lira.grupo.api.lira_api.repository.AlunoRepository;
import com.lira.grupo.api.lira_api.repository.ProfessorRepository;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Locale;
import java.util.Optional;


@Service
public class AutenticacaoService {

    private final AlunoRepository alunoRepository;
    private final ProfessorRepository professorRepository;
    private final AdminRepository adminRepository;

    public AutenticacaoService(
            AlunoRepository alunoRepository,
            ProfessorRepository professorRepository,
            AdminRepository adminRepository
    ) {
        this.alunoRepository = alunoRepository;
        this.professorRepository = professorRepository;
        this.adminRepository = adminRepository;
    }

    public Optional<UsuarioAutenticavel> buscarPorEmail(Perfil perfil, String email) {
        if (perfil == null || email == null || email.isBlank()) {
            return Optional.empty();
        }

        String emailNormalizado = email.trim().toLowerCase(Locale.ROOT);

        return switch (perfil) {
            case ALUNO -> alunoRepository.findByAlunoEmail(emailNormalizado)
                    .map(UsuarioAutenticavel.class::cast);
            case PROFESSOR -> professorRepository.findByEmailIgnoreCase(emailNormalizado)
                    .map(UsuarioAutenticavel.class::cast);
            case ADMIN -> adminRepository.findByAdminEmailIgnoreCase(emailNormalizado)
                    .map(UsuarioAutenticavel.class::cast);
        };
    }


    public UserDetailsService userDetailsService(Perfil perfil) {
        return email -> buscarPorEmail(perfil, email)
                .orElseThrow(() -> new UsernameNotFoundException("E-mail ou senha inválidos."));
    }
}
