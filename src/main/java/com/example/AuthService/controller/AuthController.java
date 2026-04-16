package com.example.AuthService.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.AuthService.entites.RefreshTokens;
import com.example.AuthService.model.UserInfoDto;
import com.example.AuthService.response.JwtResponseDto;
import com.example.AuthService.service.JwtService;
import com.example.AuthService.service.RefreshTokenService;
import com.example.AuthService.service.UserDetailsServiceImpl;

import lombok.AllArgsConstructor;


@RestController
@AllArgsConstructor
public class AuthController {

	 @Autowired
	    private JwtService jwtService;  // Access Token services

	    @Autowired
	    private RefreshTokenService refreshTokenService;

	    @Autowired
	    private UserDetailsServiceImpl userDetailsService;

	    @PostMapping("auth/v1/signup")
	    public ResponseEntity SignUp(@RequestBody UserInfoDto userInfoDto){
	        try{
	            Boolean isSignUped = userDetailsService.signupUser(userInfoDto); //
	            System.out.println("Okay 1");
	            if(Boolean.FALSE.equals(isSignUped)){
	                return new ResponseEntity<>("Already Exist", HttpStatus.BAD_REQUEST);
	            }
	            System.out.println("Okay 2");

	            RefreshTokens refreshToken = refreshTokenService.createRefreshToken(userInfoDto.getUsername());
	            System.out.println("Okay 3");

	            String jwtToken = jwtService.generateToken(userInfoDto.getUsername());
	            System.out.println("Okay 4");

//	            return new ResponseEntity<>(JwtResponseDTO
//	                    .builder()
//	                    .accessToken(jwtToken)
//	                    .token(refreshToken.getToken())
//	                    .build(), HttpStatus.OK);

	            return new ResponseEntity<>(JwtResponseDto
	                    .builder()
	                    .username(userInfoDto.getUsername())
	                    .password(userInfoDto.getPassword())
	                    .accessToken(jwtToken)
	                    .token(refreshToken.getToken())
	                    .build(), HttpStatus.OK);


	        }catch (Exception ex){
	            return new ResponseEntity<>("Exception in User Service", HttpStatus.INTERNAL_SERVER_ERROR);
	        }
	    }
	
}