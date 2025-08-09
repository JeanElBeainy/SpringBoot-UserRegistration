package com.jeanelbeainy.userregistration.models;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class UpdateUserRequest {
    private String firstName;
    private String lastName;
    private final String email;
    private String phone;
    private String address;
}
