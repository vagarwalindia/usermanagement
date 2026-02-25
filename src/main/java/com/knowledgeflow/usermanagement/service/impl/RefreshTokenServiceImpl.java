package com.knowledgeflow.usermanagement.service.impl;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.knowledgeflow.usermanagement.config.SecurityProperties;
import com.knowledgeflow.usermanagement.entity.RefreshToken;
import com.knowledgeflow.usermanagement.repo.RefreshTokenRepository;
import com.knowledgeflow.usermanagement.service.RefreshTokenService;
import com.knowledgeflow.usermanagement.util.HashUtility;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RefreshTokenServiceImpl implements RefreshTokenService {
	
    private final RefreshTokenRepository repository;
    private final SecurityProperties securityProperties;

	@Override
	public String saveRefreshToken(UUID userId, String deviceInfo, String token) {
		RefreshToken refreshToken = new RefreshToken();
		refreshToken.setUserId(userId);
		refreshToken.setTokenHash(HashUtility.sha256(token));
		refreshToken.setExpiresAt(
			    Instant.now().plus(
			        securityProperties.getRefreshTokenExpirationDays(),
			        ChronoUnit.DAYS
			    ));
		
		repository.save(refreshToken);
		
		return "";
	}


}
