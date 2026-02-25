package com.knowledgeflow.usermanagement.mapper;

import java.util.concurrent.ThreadLocalRandom;

import com.knowledgeflow.usermanagement.dto.CreateUserRequest;
import com.knowledgeflow.usermanagement.dto.CreateUserResponse;
import com.knowledgeflow.usermanagement.entity.FlowForgeUser;

public class UserMapper {
	
	public static FlowForgeUser convertUserCreationToEntity(CreateUserRequest request) {
		FlowForgeUser userEntity = new FlowForgeUser();
		userEntity.setFirstName(request.getFirstName());
		userEntity.setLastName(request.getLastName());
		userEntity.setEmailId(request.getEmailId());
		userEntity.setUsername(request.getFirstName()+ThreadLocalRandom.current().nextInt(1000, 9999));
		return userEntity;
	}

	public static CreateUserResponse convertUserEntityToUserResponseDto(FlowForgeUser entity) {
		CreateUserResponse response = new CreateUserResponse(entity.getId(), entity.getUsername(), null);
		return response;
	}

}
