package com.applykaro.zidio_internship.repositories;

import com.applykaro.zidio_internship.entities.AdminUser;
import com.applykaro.zidio_internship.enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AdminUserRepository extends JpaRepository<AdminUser,Long> {
    AdminUser findByEmail(String email);
    List<AdminUser> findByRole(Role role);
}
