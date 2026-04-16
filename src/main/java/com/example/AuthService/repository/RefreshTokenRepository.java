package com.example.AuthService.repository;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.AuthService.entites.RefreshTokens;



@Repository
public interface RefreshTokenRepository extends CrudRepository<RefreshTokens, Integer> {
	
		Optional<RefreshTokens> findByToken(String token);
}
