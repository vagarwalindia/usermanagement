package com.knowledgeflow.usermanagement.service;

import java.util.UUID;

import org.springframework.security.core.userdetails.UserDetailsService;

import com.knowledgeflow.usermanagement.dto.FlowForgeUserResponseDto;

public interface FlowForgeUserService extends UserDetailsService{
	

    FlowForgeUserResponseDto getUser(UUID id);

    void deactivateUser(UUID id);


}
