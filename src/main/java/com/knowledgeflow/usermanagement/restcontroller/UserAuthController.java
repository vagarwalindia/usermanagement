package com.knowledgeflow.usermanagement.restcontroller;

import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.knowledgeflow.usermanagement.dto.CreateUserRequest;
import com.knowledgeflow.usermanagement.dto.CreateUserResponse;
import com.knowledgeflow.usermanagement.dto.LoginRequest;
import com.knowledgeflow.usermanagement.dto.TokenResponse;
import com.knowledgeflow.usermanagement.service.AuthService;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class UserAuthController {
	private final AuthService authService;
	
	@PostMapping("/register")
	public CreateUserResponse register(@Valid @RequestBody CreateUserRequest createUserVo){
		return authService.createUser(createUserVo);		
	}
	@PostMapping("/login")
	public TokenResponse login(@Valid @RequestBody LoginRequest loginRequest, HttpServletResponse response){
		TokenResponse tokenResponse = authService.login(loginRequest);

	    Cookie cookie = new Cookie(
	            "refreshToken",
	            tokenResponse.getRefreshToken());

	    cookie.setHttpOnly(true);
	    cookie.setSecure(true);
	    cookie.setPath("/auth");
	    cookie.setMaxAge(7 * 24 * 60 * 60);

	    response.addCookie(cookie);
		return tokenResponse;		
	}
	
	@PostMapping("/refresh")
	public TokenResponse refresh(HttpServletRequest request, HttpServletResponse response){
		TokenResponse tokenResponse = authService.refresh(request);

	    Cookie cookie = new Cookie(
	            "refreshToken",
	            tokenResponse.getRefreshToken());

	    cookie.setHttpOnly(true);
	    cookie.setSecure(true);
	    cookie.setPath("/auth");
	    cookie.setMaxAge(7 * 24 * 60 * 60);

	    response.addCookie(cookie);
		return tokenResponse;		
	}
	@PostMapping("/logout")
	public Map<String, String> logout(HttpServletRequest request, HttpServletResponse response){
		authService.logout(request);
		Cookie cookie = new Cookie(
	            "refreshToken",
	            null);
	    cookie.setPath("/auth");
	    cookie.setMaxAge(0);
	    response.addCookie(cookie);
		return Map.of("message", "user loggedOut");	
	}
	

}
