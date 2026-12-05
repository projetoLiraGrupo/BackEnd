package com.lira.grupo.api.lira_api.repository;

import com.lira.grupo.api.lira_api.entity.AulaGrupo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface AulaGrupoRepository extends JpaRepository<AulaGrupo, Integer> {

    Optional<AulaGrupo> findByFkAulaIdAula(Integer idAula);

    // Aulas que ainda vão acontecer
    List<AulaGrupo> findByInicioEmAfter(LocalDateTime dataAtual);

    // Aulas que já aconteceram ou estão acontecendo
    List<AulaGrupo> findByInicioEmBefore(LocalDateTime dataAtual);
}
