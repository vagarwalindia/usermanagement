package com.knowledgeflow.usermanagement.filter;

import java.io.IOException;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.web.filter.OncePerRequestFilter;

import com.knowledgeflow.common.dto.JwtUserDto;
import com.knowledgeflow.common.util.JWTUtil;
import com.knowledgeflow.usermanagement.entity.FlowForgeUser;
import com.knowledgeflow.usermanagement.util.JwtAuthenticationToken;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class JwtRefreshFilter extends OncePerRequestFilter{
	
	private final AuthenticationManager authenticationManager;
	private final JWTUtil jwtUtil;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		if(!request.getServletPath().equalsIgnoreCase("/refresh-token")) {
			filterChain.doFilter(request, response);
			return;
		}
		
		String refreshToken = extractJwtFromRequest(request);
		if(refreshToken == null) {
			response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
			return;
		}
		JwtAuthenticationToken authenticationToken = new JwtAuthenticationToken(refreshToken);
		Authentication authResult = authenticationManager.authenticate(authenticationToken);
		if(authResult.isAuthenticated()) {
			FlowForgeUser principal =
		            (FlowForgeUser) authResult.getPrincipal();
			JwtUserDto jwtUser = JwtUserDto.builder()
		            .userId(principal.getId().toString())
		            .username(principal.getUsername())
		            .firstName(principal.getFirstName())
		            .roles(null)
		            .build();
			String newToken = jwtUtil.generateToken(jwtUser, 15);
			response.setHeader("Autorization", "Bearer "+newToken);
		}
		
	}

	private String extractJwtFromRequest(HttpServletRequest request) {
		Cookie[] cookies = request.getCookies();
		if(cookies==null) {
			return null;
		}
		String refreshToken = null;
		for(Cookie cookie: cookies) {
			if("refreshToken".equalsIgnoreCase(cookie.getName())) {
				refreshToken = cookie.getValue();
			}
		}
		return refreshToken;
	}

}
