package com.applykaro.zidio_internship.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(name = "recruiters")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Recruiter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Personal Information
    @NotBlank(message = "First name is required")
    private String firstName;

    private String middleName;

    @NotBlank(message = "Last name is required")
    private String lastName;

    @Email(message = "Invalid email address")
    @NotBlank(message = "Email is required")
    @Column(unique = true)
    private String email;

    @NotBlank(message = "Phone number is required")
    private String phoneNumber;

    // Company Details
    @NotBlank(message = "Company name is required")
    private String companyName;

    @NotBlank(message = "Company website is required")
    private String companyWebsite;

    @NotBlank(message = "Company address is required")
    private String companyAddress;

    // Professional Info
    @NotBlank(message = "Designation is required")
    private String designation;

    private String linkedInProfile;

    private String address;

    // Future Fields (can be added later if needed for search/filter)
    /*
    private String city;
    private String state;
    private String country;
    private String postalCode;
    private String countryCode;
    */
}
