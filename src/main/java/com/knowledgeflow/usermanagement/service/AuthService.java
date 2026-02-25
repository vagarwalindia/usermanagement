package com.knowledgeflow.usermanagement.service;

import com.knowledgeflow.usermanagement.dto.CreateUserRequest;
import com.knowledgeflow.usermanagement.dto.CreateUserResponse;
import com.knowledgeflow.usermanagement.dto.LoginRequest;
import com.knowledgeflow.usermanagement.dto.TokenResponse;

import jakarta.servlet.http.HttpServletRequest;

public interface AuthService {
	CreateUserResponse createUser(CreateUserRequest request);
	TokenResponse login(LoginRequest loginRequest);
	TokenResponse refresh(HttpServletRequest request);
	void logout(HttpServletRequest request);

}
