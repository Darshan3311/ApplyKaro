package com.applykaro.zidio_internship.dtos;


import com.applykaro.zidio_internship.enums.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {

    @NotBlank(message = "First Name is Required:")
    private String firstName;

    private String middleName;

    @NotBlank(message = "Last name is required")
    private String lastName;

    @Email(message = "Invalid Email")
    @NotBlank(message = "Email is Required")
    private String email;

    @Size(min=6,message = "Password must be atleast 6 characters")
    private String password;

    @NotBlank(message = "Confirm Password is required")
    private String confirmPassword;

    //    @NotBlank(message = "Role must bew specified")
    private Role role;

    @NotBlank(message = "Phone Number is Required")
    private String phoneNumber;
}