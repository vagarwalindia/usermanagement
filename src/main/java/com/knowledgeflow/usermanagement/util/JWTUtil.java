package com.knowledgeflow.usermanagement.util;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JWTUtil {
	private static final String SECRET_KEY = "dGhpc0lzQVNlY3VyZVRlc3RLZXlGb3JKV1RUb2tlbkdlbmVyYXRpb24xMjM0NTY=";
	private static final SecretKey key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));

	public String generateToken(String username, long expiryMinutes) {
		Date now = new Date();
	    Date expiry = new Date(now.getTime() + expiryMinutes * 60 * 1000);
		return Jwts.builder()
				.subject(username)
				.issuedAt(now)
				.expiration(expiry)
				.signWith(key)
				.compact();
	}
	
	public String validateAndExtractUsername(String token) {
	    try {
	        Claims claims = Jwts.parser()
	                .verifyWith(key)
	                .build()
	                .parseSignedClaims(token)
	                .getPayload();

	        return claims.getSubject();

	    } catch (JwtException e) {
	        return null;
	    }
	}
	
	public boolean validateToken(String token) {
        try {
            Jwts.parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(token);
            return true;
        } catch (Exception ex) {
            return false;
        }
    }

}
