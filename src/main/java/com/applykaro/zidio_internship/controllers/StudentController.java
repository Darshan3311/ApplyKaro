package com.applykaro.zidio_internship.controllers;

import com.applykaro.zidio_internship.dtos.StudentDTO;
import com.applykaro.zidio_internship.services.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api/students")
@Tag(name = "Student Management", description = "APIs for managing student profiles, resume uploads, and student search functionality")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // =================== CREATE OR UPDATE ===================
    @PostMapping
    @Operation(
        summary = "Create or Update Student",
        description = "Create a new student profile or update an existing one with complete student information."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Student profile saved successfully",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = StudentDTO.class))),
        @ApiResponse(responseCode = "400", description = "Invalid student data"),
        @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    @SecurityRequirement(name = "bearerAuth")
    public ResponseEntity<StudentDTO> createOrUpdateStudent(
            @Parameter(description = "Student profile information", required = true)
            @Valid @RequestBody StudentDTO studentDTO) {
        return ResponseEntity.ok(studentService.createOrUpdateStudent(studentDTO));
    }

    // =================== UPLOADS ===================
    @PostMapping("/{id}/resume")
    @Operation(
        summary = "Upload Resume",
        description = "Upload a resume file for a specific student. Supports PDF and DOC formats."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Resume uploaded successfully",
                    content = @Content(mediaType = "text/plain", schema = @Schema(type = "string"))),
        @ApiResponse(responseCode = "400", description = "Invalid file format or student ID"),
        @ApiResponse(responseCode = "404", description = "Student not found")
    })
    @SecurityRequirement(name = "bearerAuth")
    public ResponseEntity<String> uploadResume(
            @Parameter(description = "Student ID", required = true)
            @PathVariable Long id,
            @Parameter(description = "Resume file (PDF/DOC)", required = true)
            @RequestParam("file") MultipartFile file) throws IOException {
        return ResponseEntity.ok(studentService.uploadResume(id, file));
    }

    @PostMapping("/{id}/profile-image")
    @Operation(
        summary = "Upload Profile Image",
        description = "Upload a profile image for a specific student. Supports JPG, PNG formats."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Profile image uploaded successfully",
                    content = @Content(mediaType = "text/plain", schema = @Schema(type = "string"))),
        @ApiResponse(responseCode = "400", description = "Invalid file format or student ID"),
        @ApiResponse(responseCode = "404", description = "Student not found")
    })
    @SecurityRequirement(name = "bearerAuth")
    public ResponseEntity<String> uploadProfileImage(
            @Parameter(description = "Student ID", required = true)
            @PathVariable Long id,
            @Parameter(description = "Profile image file (JPG/PNG)", required = true)
            @RequestParam("file") MultipartFile file) throws IOException {
        return ResponseEntity.ok(studentService.uploadProfileImage(id, file));
    }

    // =================== DELETE ===================
    @DeleteMapping("/{id}")
    @Operation(
        summary = "Delete Student",
        description = "Delete a student profile from the system. This action cannot be undone."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Student deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Student not found"),
        @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    @SecurityRequirement(name = "bearerAuth")
    public ResponseEntity<Void> deleteStudent(
            @Parameter(description = "Student ID to delete", required = true)
            @PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    // =================== FETCH BY PRIMARY KEYS ===================
    @GetMapping("/id/{id}")
    @Operation(
        summary = "Get Student by ID",
        description = "Retrieve a student profile using their unique ID."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Student found successfully",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = StudentDTO.class))),
        @ApiResponse(responseCode = "404", description = "Student not found")
    })
    public ResponseEntity<StudentDTO> getStudentById(
            @Parameter(description = "Student ID", required = true)
            @PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    @GetMapping("/email/{email}")
    @Operation(
        summary = "Get Student by Email",
        description = "Retrieve a student profile using their email address."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Student found successfully",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = StudentDTO.class))),
        @ApiResponse(responseCode = "404", description = "Student not found")
    })
    public ResponseEntity<StudentDTO> getStudentByEmail(
            @Parameter(description = "Student email address", required = true, example = "student@email.com")
            @PathVariable String email) {
        return ResponseEntity.ok(studentService.getStudentByEmail(email));
    }

    // =================== FETCH BY FULL NAME ===================
    @GetMapping("/fullname")
    @Operation(
        summary = "Get Student by Full Name",
        description = "Retrieve a student profile using their complete name (first, middle, last)."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Student found successfully",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = StudentDTO.class))),
        @ApiResponse(responseCode = "404", description = "Student not found")
    })
    public ResponseEntity<StudentDTO> getByFullName(
            @Parameter(description = "First name", required = true, example = "John")
            @RequestParam String firstName,
            @Parameter(description = "Middle name", required = true, example = "Michael")
            @RequestParam String middleName,
            @Parameter(description = "Last name", required = true, example = "Doe")
            @RequestParam String lastName) {
        return ResponseEntity.ok(studentService.getByFullName(firstName, middleName, lastName));
    }

    // =================== FILTERS ===================
    @GetMapping("/phone/{phoneNumber}")
    @Operation(
        summary = "Get Student by Phone",
        description = "Retrieve a student profile using their phone number."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Student found successfully",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = StudentDTO.class))),
        @ApiResponse(responseCode = "404", description = "Student not found")
    })
    public ResponseEntity<StudentDTO> getByPhoneNumber(
            @Parameter(description = "Phone number", required = true, example = "+91-9876543210")
            @PathVariable String phoneNumber) {
        return ResponseEntity.ok(studentService.getByPhoneNumber(phoneNumber));
    }

    @GetMapping("/search/firstname")
    @Operation(
        summary = "Search Students by First Name",
        description = "Search for students with matching first names."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Students found successfully",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = StudentDTO.class)))
    })
    public ResponseEntity<List<StudentDTO>> searchByFirstName(
            @Parameter(description = "First name to search for", required = true, example = "John")
            @RequestParam String firstName) {
        return ResponseEntity.ok(studentService.searchByFirstName(firstName));
    }

    @GetMapping("/search/lastname")
    @Operation(
        summary = "Search Students by Last Name",
        description = "Search for students with matching last names."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Students found successfully",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = StudentDTO.class)))
    })
    public ResponseEntity<List<StudentDTO>> searchByLastName(
            @Parameter(description = "Last name to search for", required = true, example = "Doe")
            @RequestParam String lastName) {
        return ResponseEntity.ok(studentService.searchByLastName(lastName));
    }

    @GetMapping("/search/city")
    @Operation(
        summary = "Search Students by City",
        description = "Find students located in a specific city."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Students found successfully",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = StudentDTO.class)))
    })
    public ResponseEntity<List<StudentDTO>> searchByCity(
            @Parameter(description = "City name", required = true, example = "Bangalore")
            @RequestParam String city) {
        return ResponseEntity.ok(studentService.searchByCity(city));
    }

    @GetMapping("/search/state")
    @Operation(
        summary = "Search Students by State",
        description = "Find students located in a specific state."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Students found successfully",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = StudentDTO.class)))
    })
    public ResponseEntity<List<StudentDTO>> searchByState(
            @Parameter(description = "State name", required = true, example = "Karnataka")
            @RequestParam String state) {
        return ResponseEntity.ok(studentService.searchByState(state));
    }

    @GetMapping("/search/country")
    @Operation(
        summary = "Search Students by Country",
        description = "Find students located in a specific country."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Students found successfully",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = StudentDTO.class)))
    })
    public ResponseEntity<List<StudentDTO>> searchByCountry(
            @Parameter(description = "Country name", required = true, example = "India")
            @RequestParam String country) {
        return ResponseEntity.ok(studentService.searchByCountry(country));
    }

    @GetMapping("/search/qualification")
    @Operation(
        summary = "Search Students by Qualification",
        description = "Find students with specific educational qualifications."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Students found successfully",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = StudentDTO.class)))
    })
    public ResponseEntity<List<StudentDTO>> searchByQualification(
            @Parameter(description = "Educational qualification", required = true, example = "B.Tech")
            @RequestParam String qualification) {
        return ResponseEntity.ok(studentService.searchByQualification(qualification));
    }

    @GetMapping("/search/skill")
    public ResponseEntity<Page<StudentDTO>> searchBySkill(@RequestParam String skill, Pageable pageable) {
        return ResponseEntity.ok(studentService.searchBySkill(skill, pageable));
    }

    @GetMapping("/search/cgpa")
    public ResponseEntity<Page<StudentDTO>> searchByCgpa(@RequestParam Double cgpa, Pageable pageable) {
        return ResponseEntity.ok(studentService.searchByCgpaGreaterThanEqual(cgpa, pageable));
    }

    // =================== ADVANCED SEARCH ===================
    @GetMapping("/search/city-qualification")
    public ResponseEntity<List<StudentDTO>> searchByCityAndQualification(@RequestParam String city,
                                                                         @RequestParam String qualification) {
        return ResponseEntity.ok(studentService.searchByCityAndQualification(city, qualification));
    }

    @GetMapping("/search/state-qualification")
    public ResponseEntity<List<StudentDTO>> searchByStateAndQualification(@RequestParam String state,
                                                                          @RequestParam String qualification) {
        return ResponseEntity.ok(studentService.searchByStateAndQualification(state, qualification));
    }

    @GetMapping("/search/country-state")
    public ResponseEntity<List<StudentDTO>> searchByCountryAndState(@RequestParam String country,
                                                                    @RequestParam String state) {
        return ResponseEntity.ok(studentService.searchByCountryAndState(country, state));
    }
}