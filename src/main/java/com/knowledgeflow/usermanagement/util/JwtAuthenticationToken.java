package com.knowledgeflow.usermanagement.util;

import java.util.Collections;

import org.jspecify.annotations.Nullable;
import org.springframework.security.authentication.AbstractAuthenticationToken;

public class JwtAuthenticationToken extends AbstractAuthenticationToken{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 4620560919509192843L;
	private final String token;
	

	public JwtAuthenticationToken(String token) {
		super(Collections.emptyList());
		this.token = token;
		setAuthenticated(false);
	}

	public String getToken() {
		return token;
	}


	@Override
	public @Nullable Object getCredentials() {
		// TODO Auto-generated method stub
		return token;
	}

	@Override
	public @Nullable Object getPrincipal() {
		// TODO Auto-generated method stub
		return null;
	}

}
