package com.lira.grupo.api.lira_api.repository;

import com.lira.grupo.api.lira_api.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository extends JpaRepository<Admin, Integer> {

    boolean existsByAdminEmail(String adminEmail);

    boolean existsByAdminEmailAndIdAdminNot(String adminEmail, Integer idAdmin);
}