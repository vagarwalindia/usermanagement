package com.knowledgeflow.usermanagement.service.impl;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;
import java.util.Optional;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.knowledgeflow.common.dto.JwtUserDto;
import com.knowledgeflow.common.exception.BusinessException;
import com.knowledgeflow.common.util.JWTUtil;
import com.knowledgeflow.usermanagement.config.SecurityProperties;
import com.knowledgeflow.usermanagement.dto.CreateUserRequest;
import com.knowledgeflow.usermanagement.dto.CreateUserResponse;
import com.knowledgeflow.usermanagement.dto.LoginRequest;
import com.knowledgeflow.usermanagement.dto.TokenResponse;
import com.knowledgeflow.usermanagement.entity.FlowForgeUser;
import com.knowledgeflow.usermanagement.entity.RefreshToken;
import com.knowledgeflow.usermanagement.mapper.UserMapper;
import com.knowledgeflow.usermanagement.repo.FlowForgeUserRepo;
import com.knowledgeflow.usermanagement.repo.FlowForgeUserTypeRepo;
import com.knowledgeflow.usermanagement.repo.RefreshTokenRepository;
import com.knowledgeflow.usermanagement.service.AuthService;
import com.knowledgeflow.usermanagement.service.RefreshTokenService;
import com.knowledgeflow.usermanagement.util.HashUtility;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService{
	private final AuthenticationManager authenticationManager;
	private final JWTUtil jwtUtil;
	private final RefreshTokenService refreshTokenService;
	private final FlowForgeUserTypeRepo flowForgeUserTypeRepo;
	private final PasswordEncoder passwordEncoder;
	private final FlowForgeUserRepo flowForgeUserRepo;
	private final RefreshTokenRepository refreshTokenRepository;
	private final SecurityProperties securityProperties;
	
	
	@Override
	@Transactional
	public CreateUserResponse createUser(CreateUserRequest request) {
		FlowForgeUser userEntity = UserMapper.convertUserCreationToEntity(request);
		userEntity.setPassword(passwordEncoder.encode(request.getPassword()));
		userEntity.setRole(flowForgeUserTypeRepo.findById(request.getUserTypeId()).orElseThrow(() ->
        new BusinessException(2,"Invalid user type")));
		try {
			flowForgeUserRepo.saveAndFlush(userEntity);
		}catch (DataIntegrityViolationException ex) {
		    throw new BusinessException(1, "Email already exists");
		}
		catch (Exception exception) {
			throw new BusinessException(0, "Unable to save user");
		}
		CreateUserResponse responseDto = UserMapper.convertUserEntityToUserResponseDto(userEntity);
		return responseDto;
	}

	@Override
	public TokenResponse login(LoginRequest loginRequest) {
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
			Instant accessTokenExpiritionTime = Instant.now().plus(securityProperties.getAccessTokenExpirationMinutes(),ChronoUnit.MINUTES );
			String accessToken = jwtUtil.generateToken(jwtUser, securityProperties.getAccessTokenExpirationMinutes());
			String refreshToken = jwtUtil.generateToken(jwtUser, securityProperties.getRefreshTokenExpirationDays()*24*60);
			FlowForgeUser user = (FlowForgeUser)authResult.getPrincipal();
			refreshTokenService.saveRefreshToken(user.getId(), null, refreshToken);
			TokenResponse tokenResponse = new TokenResponse();
			tokenResponse.setAccessToken(accessToken);
			tokenResponse.setRefreshToken(refreshToken);
			tokenResponse.setAccessTokenExpirationTime(accessTokenExpiritionTime);
			return tokenResponse;
		}
		throw new BusinessException(403,"Invalid userId or password");
	}

	@Override
	public TokenResponse refresh(HttpServletRequest request) {
		String refreshToken = extractJwtFromRequest(request);
		if(refreshToken == null) {
			throw new BusinessException(403,"Invalid token");
		}
		String hash = HashUtility.sha256(refreshToken);
		Optional<RefreshToken> extsistingSessionOptional = refreshTokenRepository.findByTokenHashAndRevokedFalse(hash);
		if(extsistingSessionOptional.isPresent()) {
			RefreshToken session = extsistingSessionOptional.get();
			if (session.getExpiresAt().isBefore(Instant.now())) {
		        throw new RuntimeException("Refresh expired");
			}
			session.setLastUsed(Instant.now());
			Optional<FlowForgeUser> userOptional = flowForgeUserRepo.findById(session.getUserId());
			if(userOptional.isPresent()) {
				FlowForgeUser user = userOptional.get();
				JwtUserDto jwtUser = JwtUserDto.builder()
			            .userId(user.getId().toString())
			            .username(user.getUsername())
			            .firstName(user.getFirstName())
			            .roles(null)
			            .build();
			String newToken = jwtUtil.generateToken(jwtUser, securityProperties.getAccessTokenExpirationMinutes());
			session.setLastUsed(Instant.now());
			refreshTokenRepository.save(session);
			TokenResponse tokenResponse = new TokenResponse();
			tokenResponse.setAccessToken(newToken);
			tokenResponse.setRefreshToken(refreshToken);
			return tokenResponse;
			}
			
		}
		throw new BusinessException(403,"Invalid userId or password");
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

	@Override
	public void logout(HttpServletRequest request) {
		String refreshToken = extractJwtFromRequest(request);
		if(refreshToken == null) {
			throw new BusinessException(403,"Invalid token");
		}
		String hash = HashUtility.sha256(refreshToken);
		Optional<RefreshToken> extsistingSessionOptional = refreshTokenRepository.findByTokenHashAndRevokedFalse(hash);
		if(extsistingSessionOptional.isPresent()) {
			RefreshToken session = extsistingSessionOptional.get();
			session.setRevoked(true);
			refreshTokenRepository.save(session);
		}
	}

	
	

}
