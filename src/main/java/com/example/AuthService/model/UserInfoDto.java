package com.example.AuthService.model;


import com.example.AuthService.entites.Users;

import tools.jackson.databind.PropertyNamingStrategies;

import tools.jackson.databind.annotation.JsonNaming;

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class UserInfoDto extends Users {

	private String firstName;
	
	private String lastName;
	
	private long phoneNumber;
	
	private String email;
	
}