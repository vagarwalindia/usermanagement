package com.knowledgeflow.usermanagement.dto;

import java.util.UUID;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateUserRequest {

    @NotBlank
    private String firstName;

    private String lastName;

    @Email
    @NotBlank(message = "emailId should not be blank")
    private String emailId;

    @NotNull
    private UUID userTypeId;

    @NotBlank
    private String password;
}
