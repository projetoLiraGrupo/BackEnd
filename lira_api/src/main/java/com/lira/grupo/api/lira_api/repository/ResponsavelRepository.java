package com.lira.grupo.api.lira_api.repository;

import com.lira.grupo.api.lira_api.entity.Responsavel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResponsavelRepository extends JpaRepository<Responsavel, Integer> {

    public boolean existsById(Integer id);
}
