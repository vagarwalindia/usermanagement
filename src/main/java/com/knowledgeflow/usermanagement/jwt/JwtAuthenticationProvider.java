package com.knowledgeflow.usermanagement.jwt;

import org.jspecify.annotations.Nullable;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;

import com.knowledgeflow.usermanagement.util.JWTUtil;
import com.knowledgeflow.usermanagement.util.JwtAuthenticationToken;

public class JwtAuthenticationProvider implements AuthenticationProvider{
	private JWTUtil jwtUtil;
	private UserDetailsService userDetailsService;
	
	

	public JwtAuthenticationProvider(JWTUtil jwtUtil, UserDetailsService userDetailsService) {
		this.jwtUtil = jwtUtil;
		this.userDetailsService = userDetailsService;
	}

	@Override
	public @Nullable Authentication authenticate(Authentication authentication) throws AuthenticationException {
		String token = ((JwtAuthenticationToken) authentication).getToken();
		String username = jwtUtil.validateAndExtractUsername(token);
		if (username==null) {
			throw new BadCredentialsException("Invalid JWT Token");
		}
		UserDetails userDetails = userDetailsService.loadUserByUsername(username);
		return new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
	}

	@Override
	public boolean supports(Class<?> authentication) {
		return JwtAuthenticationToken.class.isAssignableFrom(authentication);
	}

}
