package com.applykaro.zidio_internship.dtos;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmailRequestDTO {

    @Email(message = "Invalid Email address")
    @NotBlank(message = "Reciepint email is required")
    public String to;

    @NotBlank(message = "Subject is Required")
    public String subject;

    @NotBlank(message = "Message body is required")
    public String body;

}
