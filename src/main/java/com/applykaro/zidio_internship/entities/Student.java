package com.applykaro.zidio_internship.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "students")
@AllArgsConstructor
@NoArgsConstructor
@Data
@EntityListeners(AuditingEntityListener.class)
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Basic details
    private String firstName;
    private String middleName;
    private String lastName;
    private String email;
    private String phoneNumber;

    // Academic and Professional
    private String qualification;
    private String specialization;
    private Double cgpa;
    private Integer graduationYear;

    // Skills & Resume
    @ElementCollection
    @CollectionTable(name = "student_skills", joinColumns = @JoinColumn(name = "student_id"))
    @Column(name = "skill")
    private List<String> skills;

//    @ElementCollection
//    @CollectionTable(name = "student_experiences", joinColumns = @JoinColumn(name = "student_id"))
//    private List<Experience> experiences;
//
//    @ElementCollection
//    @CollectionTable(name = "student_certifications", joinColumns = @JoinColumn(name = "student_id"))
//    private List<Certification> certifications;

    private String resumeURL;
    private String linkedInURL;
    private String githubURL;

    // Personal
    private LocalDate dateOfBirth;
    private String gender;

    // Location
    private String address;
    private String city;
    private String state;
    private String country;

    // Preferences
    private String preferredJobType;
    private String preferredLocation;

    @Column(nullable = false)
    private String university;

    @Column(nullable = false)
    private String degree;

    private String profileImageUrl;

    @Column(length = 100)
    private String headline;

    @Column(length = 1000)
    private String bio;

    @Column(nullable = false)
    private boolean isProfileComplete;

    @Enumerated(EnumType.STRING)
    private StudentStatus status = StudentStatus.ACTIVE;

    @CreatedDate
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;

    public enum StudentStatus {
        ACTIVE, INACTIVE
    }
//
//    @Embeddable
//    public static class Experience {
//        private String company;
//        private String role;
//        private LocalDate startDate;
//        private LocalDate endDate;
//        private String description;
//    }
//
//    @Embeddable
//    public static class Certification {
//        private String name;
//        private String issuer;
//        private LocalDate issueDate;
//        private String certificateUrl;
//    }
}