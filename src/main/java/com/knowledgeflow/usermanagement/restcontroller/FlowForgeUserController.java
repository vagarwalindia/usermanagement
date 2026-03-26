package com.knowledgeflow.usermanagement.restcontroller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.knowledgeflow.common.base.anotate.CurrentUser;
import com.knowledgeflow.common.dto.UserContext;

@RestController
@RequestMapping("/v1/user")
public class FlowForgeUserController{
	
	@GetMapping("/fetchUser")
	public Map<String, String> fetchUser(@CurrentUser UserContext user){
		return Map.of("message", "user fetched by "+user.firstName());	
	}

}
