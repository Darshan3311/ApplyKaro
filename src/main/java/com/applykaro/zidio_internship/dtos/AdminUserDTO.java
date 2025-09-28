package com.applykaro.zidio_internship.dtos;

import com.applykaro.zidio_internship.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AdminUserDTO {

    private Long id;

    private String firstName;
    private String middleName;
    private String lastName;

    private String email;

    private Role role;

    private boolean active;
    private boolean blocked;
}
