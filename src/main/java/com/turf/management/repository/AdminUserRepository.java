package com.turf.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.turf.management.model.AdminUser;

public interface AdminUserRepository extends JpaRepository<AdminUser, Long> {
    // Custom method to find admin user by username
    AdminUser findByUsername(String username);
}
