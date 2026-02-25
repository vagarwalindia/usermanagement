package com.knowledgeflow.usermanagement.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;

import lombok.Data;

@Data
public class FlowForgeUserResponseDto implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -4771020877268728407L;
	private UUID id;
	private String firstName;
	private String lastName;
	private String emailId;
	private String userType;
	private Instant createdAt; 
	private Instant updatedAt;
	private Boolean isActive;
	

}
