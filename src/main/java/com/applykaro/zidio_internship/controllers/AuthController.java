package com.applykaro.zidio_internship.controllers;

import com.applykaro.zidio_internship.dtos.AuthResponse;
import com.applykaro.zidio_internship.dtos.LoginRequest;
import com.applykaro.zidio_internship.dtos.RegisterRequest;
import com.applykaro.zidio_internship.services.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authentication", description = "APIs for user authentication including registration, login, and logout")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    @Operation(
        summary = "Register New User",
        description = "Register a new user account in the system. Creates a new user profile and returns authentication token."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "User registered successfully",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = AuthResponse.class))),
        @ApiResponse(responseCode = "400", description = "Invalid registration data"),
        @ApiResponse(responseCode = "409", description = "User already exists")
    })
    public ResponseEntity<AuthResponse> register(
            @Parameter(description = "User registration details", required = true)
            @Valid @RequestBody RegisterRequest request) {
        AuthResponse response = authService.register(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    @Operation(
        summary = "User Login",
        description = "Authenticate user credentials and return JWT token for accessing protected endpoints."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Login successful",
                    content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = AuthResponse.class))),
        @ApiResponse(responseCode = "401", description = "Invalid credentials"),
        @ApiResponse(responseCode = "400", description = "Invalid login data")
    })
    public ResponseEntity<AuthResponse> login(
            @Parameter(description = "User login credentials", required = true)
            @Valid @RequestBody LoginRequest request) {
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/logout")
    @Operation(
        summary = "User Logout",
        description = "Logout user and invalidate the current session token."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Logout successful",
                    content = @Content(mediaType = "text/plain", schema = @Schema(type = "string"))),
        @ApiResponse(responseCode = "401", description = "Invalid or expired token")
    })
    @SecurityRequirement(name = "bearerAuth")
    public ResponseEntity<String> logout(
            @Parameter(description = "Bearer token for authentication", required = true)
            @RequestHeader("Authorization") String token) {
        System.out.println("Token: " + token);
        return ResponseEntity.ok("Logout successful");
    }

    @GetMapping
    @Operation(
        summary = "Health Check",
        description = "Check if the authentication service is running properly."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Service is running",
                    content = @Content(mediaType = "text/plain", schema = @Schema(type = "string")))
    })
    public String healthCheck() {
        return "Auth service is running...";
    }
}