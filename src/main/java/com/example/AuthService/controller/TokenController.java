package com.example.AuthService.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.AuthService.entites.RefreshTokens;
import com.example.AuthService.repository.RefreshTokenRepository;
import com.example.AuthService.request.AuthRequestDto;
import com.example.AuthService.request.RefreshTokenRequestDto;
import com.example.AuthService.response.JwtResponseDto;
import com.example.AuthService.service.JwtService;
import com.example.AuthService.service.RefreshTokenService;


@RestController
public class TokenController {

	@Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private RefreshTokenService refreshTokenService;

    @Autowired
    private RefreshTokenRepository refreshTokenRepository;

    @Autowired
    private JwtService jwtService;

    @PostMapping("auth/v1/login")
    public ResponseEntity<JwtResponseDto> AuthenticateAndGetToken(@RequestBody AuthRequestDto authRequestDTO){

        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authRequestDTO.getUsername(), authRequestDTO.getPassword()));

        System.out.println(authentication);

        System.out.println("-------------"+authentication.isAuthenticated());


        if(authentication.isAuthenticated()){

            RefreshTokens refreshToken = refreshTokenService.createRefreshToken(authRequestDTO.getUsername());

            // here also have to create the access token
            String accessToken = jwtService.generateToken(authRequestDTO.getUsername());

            // Also need to save the refreshToken in the db
            refreshTokenRepository.save(refreshToken);


//            return new ResponseEntity<>(JwtResponseDTO.builder()
//                    .accessToken(jwtService.GenerateToken(authRequestDTO.getUsername()))
//                    .token(refreshToken.getToken())
//                    .build(), HttpStatus.OK);

            return new ResponseEntity<>(JwtResponseDto
                    .builder()
                    .username(authRequestDTO.getUsername())
                    .accessToken(accessToken)
                    .token(refreshToken.getToken())
                    .build(), HttpStatus.OK);

        } else {
            return new ResponseEntity<>(JwtResponseDto.builder().build(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("auth/v1/refreshToken")
    public ResponseEntity<JwtResponseDto> refreshToken(@RequestBody RefreshTokenRequestDto refreshTokenRequestDTO) {
        return refreshTokenService.findByToken(refreshTokenRequestDTO.getToken())
                .map(refreshTokenService::verifyExpiration)
                .map(RefreshTokens::getUsers)
                .map(userInfo -> JwtResponseDto.builder()
                        .accessToken(jwtService.generateToken(userInfo.getUsername()))
                        .token(refreshTokenRequestDTO.getToken())
                        .build()
                ).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(JwtResponseDto.builder()
                                .accessToken("")
                                .token("")
                                .build()));
    }
	
}