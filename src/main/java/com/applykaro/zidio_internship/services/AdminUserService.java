package com.applykaro.zidio_internship.services;

import com.applykaro.zidio_internship.dtos.AdminUserDTO;
import com.applykaro.zidio_internship.entities.AdminUser;
import com.applykaro.zidio_internship.enums.Role;
import com.applykaro.zidio_internship.repositories.AdminUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import static org.apache.coyote.http11.Constants.a;

@Service
public class AdminUserService {

    @Autowired
    private AdminUserRepository adminUserRepository;

    public List<AdminUserDTO> getAllUsers() {
        return adminUserRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }
    public AdminUserDTO blockUserById(Long id) {
        AdminUser adminUser = adminUserRepository.findById(id).orElse(null);
        if (adminUser != null) {
            adminUser.setBlocked(true);
            adminUserRepository.save(adminUser);
            return toDTO(adminUser);
        }
        return null;
    }
    public AdminUserDTO unBlockUserById(Long id) {
        AdminUser adminUser = adminUserRepository.findById(id).orElse(null);
        if (adminUser != null) {
            adminUser.setBlocked(false);
            adminUserRepository.save(adminUser);
            return toDTO(adminUser);
        }
        return null;
    }
    public List<AdminUserDTO> getUsersByRole(Role role) {
        return adminUserRepository.findByRole(role).stream().map(this::toDTO).collect(Collectors.toList());
    }

    public AdminUserDTO updateStatus(Long id, boolean isActive) {
        AdminUser adminUser = adminUserRepository.findById(id).orElse(null);
        if (adminUser == null)throw new RuntimeException("User not found");
        adminUser.setActive(isActive);
        adminUserRepository.save(adminUser);
        return toDTO(adminUser);

    }


    private AdminUserDTO toDTO(AdminUser adminUser) {
        return new AdminUserDTO(
                adminUser.getId(),
                adminUser.getFirstName(),
                adminUser.getMiddleName(),
                adminUser.getLastName(),
                adminUser.getEmail(),
                adminUser.getRole(),
                adminUser.isActive(),
                adminUser.isBlocked()
        );
    }
}

