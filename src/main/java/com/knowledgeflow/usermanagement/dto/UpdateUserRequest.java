package com.knowledgeflow.usermanagement.dto;

import java.util.UUID;

import lombok.Data;

@Data
public class UpdateUserRequest {

    private String firstName;
    private String lastName;
    private UUID userTypeId;
    private Boolean active;
}
