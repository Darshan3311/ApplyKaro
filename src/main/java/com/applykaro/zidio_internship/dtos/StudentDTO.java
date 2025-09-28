package com.applykaro.zidio_internship.dtos;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentDTO {

    private Long id;

    // Name Details
    @NotBlank(message = "First Name is required")
    private String firstName;

    private String middleName;

    @NotBlank(message = "Last Name is required")
    private String lastName;

    // Contact
    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Phone Number is required")
    @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be 10 digits")
    private String phoneNumber;

    // Academic
    @NotBlank(message = "Qualification is required")
    private String qualification;

    private String specialization;

    @DecimalMin(value = "0.0", inclusive = true, message = "CGPA must be non-negative")
    @DecimalMax(value = "10.0", inclusive = true, message = "CGPA must be at most 10.0")
    private Double cgpa;

    @Min(value = 1900, message = "Graduation year must be valid")
    @Max(value = 2100, message = "Graduation year must be valid")
    private Integer graduationYear;

    @ElementCollection
    @CollectionTable(name = "student_skills", joinColumns = @JoinColumn(name = "student_id"))
    @Column(name = "skill")
    private List<String> skills;

//    @ElementCollection
//    private List<Experience> experiences;
//
//    @ElementCollection
//    private List<Certification> certifications;

    @Pattern(regexp = "^(https?://)?([\\da-z.-]+)\\.([a-z.]{2,6})([/\\w .-]*)*/?$", message = "Invalid resume URL")
    private String resumeURL;

    @Pattern(regexp = "^(https?://)?([\\da-z.-]+)\\.([a-z.]{2,6})([/\\w .-]*)*/?$", message = "Invalid LinkedIn URL")
    private String linkedInURL;

    @Pattern(regexp = "^(https?://)?([\\da-z.-]+)\\.([a-z.]{2,6})([/\\w .-]*)*/?$", message = "Invalid GitHub URL")
    private String githubURL;

    // Personal
    @Past(message = "Date of birth must be in the past")
    private LocalDate dateOfBirth;

    private String gender;

    // Location
    @NotBlank(message = "Address is required")
    private String address;

    @NotBlank(message = "City is required")
    private String city;

    @NotBlank(message = "State is required")
    private String state;

    @NotBlank(message = "Country is required")
    private String country;

    private String preferredJobType;
    private String preferredLocation;

    @NotBlank(message = "University is required")
    private String university;

    @NotBlank(message = "Degree is required")
    private String degree;

    @Pattern(regexp = "^(https?://)?([\\da-z.-]+)\\.([a-z.]{2,6})([/\\w .-]*)*/?$", message = "Invalid profile image URL")
    private String profileImageUrl;

    @Size(max = 100, message = "Headline should be less than 100 characters")
    private String headline;

    @Size(max = 1000, message = "Bio should be less than 1000 characters")
    private String bio;

    private boolean isProfileComplete;

    private String status;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @Embeddable
    public static class Experience {
        @NotBlank(message = "Company name is required")
        private String company;
        @NotBlank(message = "Role is required")
        private String role;
        @Past(message = "Start date must be in the past")
        private LocalDate startDate;
        private LocalDate endDate;
        private String description;
    }

    @Embeddable
    public static class Certification {
        @NotBlank(message = "Certification name is required")
        private String name;
        @NotBlank(message = "Issuer is required")
        private String issuer;
        @Past(message = "Issue date must be in the past")
        private LocalDate issueDate;
        @Pattern(regexp = "^(https?://)?([\\da-z.-]+)\\.([a-z.]{2,6})([/\\w .-]*)*/?$", message = "Invalid certificate URL")
        private String certificateUrl;
    }
}