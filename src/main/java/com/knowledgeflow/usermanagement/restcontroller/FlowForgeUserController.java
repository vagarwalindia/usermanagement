package com.knowledgeflow.usermanagement.restcontroller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/user")
public class FlowForgeUserController{
	
	@GetMapping("/fetchUser")
	public Map<String, String> fetchUser(){
		return Map.of("message", "user fetched");	
	}

}
