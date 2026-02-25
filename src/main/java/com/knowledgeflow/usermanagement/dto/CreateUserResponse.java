package com.knowledgeflow.usermanagement.dto;

import java.io.Serializable;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateUserResponse implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 386889425056979595L;
	private UUID userId;
	private String username;
	private String status;

}
