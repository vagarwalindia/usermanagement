package com.knowledgeflow.usermanagement.service.impl;

import java.util.UUID;

import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.knowledgeflow.usermanagement.dto.FlowForgeUserResponseDto;
import com.knowledgeflow.usermanagement.entity.FlowForgeUser;
import com.knowledgeflow.usermanagement.repo.FlowForgeUserRepo;
import com.knowledgeflow.usermanagement.service.FlowForgeUserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FlowForgeUserServiceImpl implements FlowForgeUserService {
	private final FlowForgeUserRepo flowForgeUserRepo;
	@Override
	public FlowForgeUserResponseDto getUser(UUID id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deactivateUser(UUID id) {
		// TODO Auto-generated method stub

	}

	@Override
	public FlowForgeUser loadUserByUsername(String username) throws UsernameNotFoundException {
		return flowForgeUserRepo.findByUsername(username)
				.orElseThrow(() -> new UsernameNotFoundException("User not found"));
	}

}
