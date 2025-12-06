package com.spk.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.spk.model.Admin;

public interface AdminRepository extends JpaRepository<Admin, Long> {

    Admin findByUsername(String username);
}
