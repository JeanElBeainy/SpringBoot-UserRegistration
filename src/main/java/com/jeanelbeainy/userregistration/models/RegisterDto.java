package com.jeanelbeainy.userregistration.models;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterDto {

    private int id;
    @NotEmpty
    private String firstName;

    @NotEmpty
    private String lastName;

    @NotEmpty
    @Email
    private String email;

    private String phone;
    private String address;

    @Size(min = 6, max = 50, message = "Password must be between 6 and 50 characters")
    private String password;
    private String confirmPassword;
}
