package com.lira.grupo.api.lira_api.repository;

import com.lira.grupo.api.lira_api.entity.Professor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ProfessorRepository extends JpaRepository<Professor, Integer> {

}