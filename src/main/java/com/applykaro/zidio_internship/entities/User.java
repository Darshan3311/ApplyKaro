package com.applykaro.zidio_internship.entities;

import com.applykaro.zidio_internship.dtos.RegisterRequest;
import com.applykaro.zidio_internship.enums.Role;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long userId;
    private String firstName;
    private String middleName;
    private String lastName;

    @Column(unique = true)
    private String email;

    private String phoneNumber;
    private String password;


    @Enumerated(EnumType.STRING)
    private Role role;


    @Column(name = "is_email_verified", nullable = false)
    private boolean isEmailVerified = false; // default to false

    public User(RegisterRequest request) {
        setFirstName(request.getFirstName());
        setMiddleName(request.getMiddleName());
        setLastName(request.getLastName());
        setEmail(request.getEmail());
        setPhoneNumber(request.getPhoneNumber());
        setPassword(request.getPassword());
        setRole(request.getRole());
        
    }
}