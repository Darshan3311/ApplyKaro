package com.applykaro.zidio_internship.controllers;


import com.applykaro.zidio_internship.dtos.AdminUserDTO;
import com.applykaro.zidio_internship.enums.Role;
import com.applykaro.zidio_internship.services.AdminUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admins")
public class AdminUserController {

    @Autowired
    private AdminUserService adminUserService;

    @GetMapping("/users")
    public ResponseEntity<List<AdminUserDTO>> getAllUsers() {
        return ResponseEntity.ok(adminUserService.getAllUsers());
    }

    @GetMapping("/role/{role}")
    public ResponseEntity<List<AdminUserDTO>> getByRole(@PathVariable Role role) {
        return ResponseEntity.ok(adminUserService.getUsersByRole(role));

    }

    @PutMapping("/{id}/status")
    public ResponseEntity<AdminUserDTO> updateUserStatus(@RequestParam Long id,@RequestParam boolean active) {
        return ResponseEntity.ok(adminUserService.updateStatus(id,active));
    }

    @PutMapping("/{id}/block")
    public ResponseEntity<AdminUserDTO> blockUser(@PathVariable Long id) {
        AdminUserDTO adminUserDTO = adminUserService.blockUserById(id);
        if (adminUserDTO == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(adminUserDTO);
    }

    @PutMapping("/{id}/unBlock")
    public ResponseEntity<AdminUserDTO> unBlockUser(@PathVariable Long id) {
        AdminUserDTO adminUserDT=adminUserService.unBlockUserById(id);
        if (adminUserDT == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(adminUserDT);

    }


}
