package com.applykaro.zidio_internship.controllers;

import com.applykaro.zidio_internship.dtos.RecruiterDTO;
import com.applykaro.zidio_internship.services.RecruiterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/recruiters")
public class RecruiterController {

    @Autowired
    private RecruiterService recruiterService;

    // Create or Update Recruiter
    @PostMapping()
    public ResponseEntity<RecruiterDTO> createOrUpdateRecruiter(@RequestBody RecruiterDTO recruiterDTO) {
        RecruiterDTO savedRecruiter = recruiterService.createOrUpdateRecruiter(recruiterDTO);
        return ResponseEntity.ok(savedRecruiter);
    }

    // Get recruiter by full name
    @GetMapping("/by-name")
    public ResponseEntity<RecruiterDTO> getByFullName(
            @RequestParam String firstName,
            @RequestParam(required = false) String middleName,
            @RequestParam String lastName
    ) {
        RecruiterDTO recruiter = recruiterService.getByFullName(firstName, middleName, lastName);
        return ResponseEntity.ok(recruiter);
    }

    // Get recruiter by email
    @GetMapping("/by-email/{email}")
    public ResponseEntity<RecruiterDTO> getByEmail(@PathVariable String email) {
        RecruiterDTO recruiter = recruiterService.getByEmail(email);
        return ResponseEntity.ok(recruiter);
    }

    // Get recruiter by designation
    @GetMapping("/by-designation")
    public ResponseEntity<RecruiterDTO> getByDesignation(@RequestParam String designation) {
        RecruiterDTO recruiter = recruiterService.getByDesignation(designation);
        return ResponseEntity.ok(recruiter);
    }

    // Get recruiter by company name
    @GetMapping("/by-company-name")
    public ResponseEntity<RecruiterDTO> getByCompanyName(@RequestParam String companyName) {
        RecruiterDTO recruiter = recruiterService.getByCompanyName(companyName);
        return ResponseEntity.ok(recruiter);
    }

    // Get recruiter by company website
    @GetMapping("/by-company-website")
    public ResponseEntity<RecruiterDTO> getByCompanyWebsite(@RequestParam String companyWebsite) {
        RecruiterDTO recruiter = recruiterService.getByCompanyWebsite(companyWebsite);
        return ResponseEntity.ok(recruiter);
    }
}
