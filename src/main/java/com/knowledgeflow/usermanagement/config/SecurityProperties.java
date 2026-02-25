package com.knowledgeflow.usermanagement.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import lombok.Data;

@ConfigurationProperties(prefix = "security")
@Data
public class SecurityProperties {
	
	private long refreshTokenExpirationDays;
	private long accessTokenExpirationMinutes;

}
