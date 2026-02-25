package com.knowledgeflow.usermanagement.service;

import java.util.UUID;

public interface RefreshTokenService {
	public String saveRefreshToken(UUID userId, String deviceInfo, String token);

}
