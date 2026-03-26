package com.knowledgeflow.usermanagement.filter;

import java.io.IOException;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.filter.OncePerRequestFilter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.knowledgeflow.common.dto.JwtUserDto;
import com.knowledgeflow.common.util.JWTUtil;
import com.knowledgeflow.usermanagement.dto.LoginRequest;
import com.knowledgeflow.usermanagement.entity.FlowForgeUser;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter{
	
	private final AuthenticationManager authenticationManager;
	private final JWTUtil jwtUtil;
	
	

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		if(!request.getServletPath().equals("/generate-token")) {
			filterChain.doFilter(request, response);
			return;
		}
		ObjectMapper objectMapper = new ObjectMapper();
		LoginRequest loginRequest = objectMapper.readValue(request.getInputStream(), LoginRequest.class);
		UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword());
		Authentication authResult = authenticationManager.authenticate(authToken);
		
		if(authResult.isAuthenticated()) {
			FlowForgeUser principal =
		            (FlowForgeUser) authResult.getPrincipal();
			JwtUserDto jwtUser = JwtUserDto.builder()
		            .userId(principal.getId().toString())
		            .username(principal.getUsername())
		            .firstName(principal.getFirstName())
		            .roles(null)
		            .build();
			String token = jwtUtil.generateToken(jwtUser, 5);
			response.setHeader("Authorization", "Bearer "+token);
			String refreshToken = jwtUtil.generateToken(jwtUser, 7*24*60);
			Cookie refreshCookie = new Cookie("refreshToken", refreshToken);
			refreshCookie.setHttpOnly(true);
			refreshCookie.setSecure(true);
			refreshCookie.setPath("/refresh-token");
			refreshCookie.setMaxAge(7*24*60*60);
			response.addCookie(refreshCookie);
		}
	}

}
