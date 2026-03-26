package com.knowledgeflow.usermanagement.dto;

import java.io.Serializable;
import java.time.Instant;

import lombok.Data;

@Data
public class TokenResponse implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1632819266145673865L;
    private String accessToken;
    private String refreshToken;
    private Instant accessTokenExpirationTime;

}
