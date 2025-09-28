package com.applykaro.zidio_internship.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RecruiterDTO {

    private Long id;

    // Personal Information
    @NotBlank(message = "First name is required")
    private String firstName;

    private String middleName;

    @NotBlank(message = "Last name is required")
    private String lastName;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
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

    // Future expansion (optional)
    /*
    private String city;
    private String state;
    private String country;
    private String postalCode;
    private String countryCode;
    */
}
