package com.applykaro.zidio_internship.controllers;

import com.applykaro.zidio_internship.dtos.JobPostDTO;
import com.applykaro.zidio_internship.services.JobPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
@RequestMapping("/api/jobPosts")
@Tag(name = "Job Posts", description = "APIs for managing job postings including creation, search, and filtering")
public class JobPostController {

    @Autowired
    private JobPostService jobPostService;

    @PostMapping
    @Operation(
        summary = "Create Job Post",
        description = "Create a new job posting. Requires recruiter authentication."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Job post created successfully",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = JobPostDTO.class))),
        @ApiResponse(responseCode = "400", description = "Invalid job post data"),
        @ApiResponse(responseCode = "401", description = "Unauthorized - Authentication required")
    })
    @SecurityRequirement(name = "bearerAuth")
    public ResponseEntity<JobPostDTO> createJobPost(
            @Parameter(description = "Job post details", required = true)
            @RequestBody JobPostDTO jobPostDTO) {
        return ResponseEntity.ok(jobPostService.postJob(jobPostDTO));
    }

    @GetMapping("/recruiter")
    @Operation(
        summary = "Get Jobs by Recruiter Email",
        description = "Retrieve all job posts created by a specific recruiter using their email address."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Jobs retrieved successfully",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = JobPostDTO.class)))
    })
    public ResponseEntity<List<JobPostDTO>> getByPostedEmail(
            @Parameter(description = "Recruiter's email address", required = true, example = "recruiter@company.com")
            @RequestParam String email) {
        return ResponseEntity.ok(jobPostService.getByPostedByEmail(email));
    }

    @GetMapping("/jobByTitle")
    @Operation(
        summary = "Search Jobs by Title",
        description = "Find job posts that match the specified job title."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Jobs found successfully",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = JobPostDTO.class)))
    })
    public ResponseEntity<List<JobPostDTO>> getJobByTitle(
            @Parameter(description = "Job title to search for", required = true, example = "Software Engineer")
            @RequestParam String jobTitle) {
        return ResponseEntity.ok(jobPostService.getJobByTitle(jobTitle));
    }

    @GetMapping("/jobByDescription")
    @Operation(
        summary = "Search Jobs by Description",
        description = "Find job posts that contain specific keywords in the job description."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Jobs found successfully",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = JobPostDTO.class)))
    })
    public ResponseEntity<List<JobPostDTO>> getJobByJobDescription(
            @Parameter(description = "Keywords to search in job description", required = true, example = "Java Spring")
            @RequestParam String jobDescription) {
        return ResponseEntity.ok(jobPostService.getJobByJobDescription(jobDescription));
    }

    @GetMapping("/jobByLocation")
    @Operation(
        summary = "Search Jobs by Location",
        description = "Find job posts in a specific location or city."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Jobs found successfully",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = JobPostDTO.class)))
    })
    public ResponseEntity<List<JobPostDTO>> getJobByJobLocation(
            @Parameter(description = "Job location to search for", required = true, example = "Bangalore")
            @RequestParam String jobLocation) {
        return ResponseEntity.ok(jobPostService.getJobByJobLocation(jobLocation));
    }

    @GetMapping("/jobByType")
    @Operation(
        summary = "Search Jobs by Type",
        description = "Find job posts of a specific employment type (Full-time, Part-time, Contract, etc.)."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Jobs found successfully",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = JobPostDTO.class)))
    })
    public ResponseEntity<List<JobPostDTO>> getJobByJobtype(
            @Parameter(description = "Job type to filter by", required = true, example = "Full-time")
            @RequestParam String jobType) {
        return ResponseEntity.ok(jobPostService.getJobByJobType(jobType));
    }

    @GetMapping("/jobByCompanyName")
    @Operation(
        summary = "Search Jobs by Company",
        description = "Find job posts from a specific company."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Jobs found successfully",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = JobPostDTO.class)))
    })
    public ResponseEntity<List<JobPostDTO>> getJobByCompanyName(
            @Parameter(description = "Company name to search for", required = true, example = "Tech Corp")
            @RequestParam String companyName) {
        return ResponseEntity.ok(jobPostService.getJobByCompanyName(companyName));
    }

    @GetMapping("/jobByDescriptionAndJobType")
    @Operation(
        summary = "Search Jobs by Description and Type",
        description = "Find job posts that match both description keywords and job type criteria."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Jobs found successfully",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = JobPostDTO.class)))
    })
    public ResponseEntity<List<JobPostDTO>> getJobByJobDescriptionAndJobType(
            @Parameter(description = "Keywords to search in job description", required = true, example = "Java Spring")
            @RequestParam String jobDescription,
            @Parameter(description = "Job type to filter by", required = true, example = "Full-time")
            @RequestParam String jobType) {
        return ResponseEntity.ok(jobPostService.getJobByJobDescriptionAndJobType(jobDescription, jobType));
    }

    @GetMapping("/jobByDescriptionAndJobLocation")
    @Operation(
        summary = "Search Jobs by Description and Location",
        description = "Find job posts that match both description keywords and location criteria."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Jobs found successfully",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = JobPostDTO.class)))
    })
    public ResponseEntity<List<JobPostDTO>> getJobByJobDescriptionAndJobLocation(
            @Parameter(description = "Keywords to search in job description", required = true, example = "Java Spring")
            @RequestParam String jobDescription,
            @Parameter(description = "Job location to search for", required = true, example = "Bangalore")
            @RequestParam String jobLocation) {
        return ResponseEntity.ok(jobPostService.getJobByJobDescriptionAndJobLocation(jobDescription, jobLocation));
    }
}
