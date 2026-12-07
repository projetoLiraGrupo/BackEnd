package com.lira.grupo.api.lira_api.repository;

import com.lira.grupo.api.lira_api.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AdminRepository extends JpaRepository<Admin, Integer> {

    Optional<Admin> findByAdminEmailIgnoreCase(String adminEmail);

    boolean existsByAdminEmailIgnoreCase(String adminEmail);

    boolean existsByAdminEmailIgnoreCaseAndIdAdminNot(String adminEmail, Integer idAdmin);
}
