package com.example.AuthService.service;


import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.AuthService.entites.RefreshTokens;
import com.example.AuthService.entites.Users;
import com.example.AuthService.repository.RefreshTokenRepository;
import com.example.AuthService.repository.UserRepository;



@Service
public class RefreshTokenService {

	@Autowired
	RefreshTokenRepository refreshtokenRepository;
	
	@Autowired
	UserRepository userRepository;
	
	public RefreshTokens createRefreshToken(String username) {
		Users userInfo = userRepository.findByUsername(username);
		RefreshTokens refreshToken = RefreshTokens.builder().users(userInfo)
		.token(UUID.randomUUID().toString())
		.expiryDate(Instant.now().plusSeconds(2 * 60 * 60))
		.build();
		return refreshtokenRepository.save(refreshToken);
	}
	
	public RefreshTokens verifyExpiration(RefreshTokens token) {
		if(token.getExpiryDate().compareTo(Instant.now())<0) {
			refreshtokenRepository.delete(token);
			throw new RuntimeException(token.getToken() + "Refresh Token is Expired...Please make a new Login!");
		}
		return token;
	}
	
	public Optional<RefreshTokens> findByToken(String token){
		return refreshtokenRepository.findByToken(token);
	}
	
	
	
}