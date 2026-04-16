package com.example.AuthService.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.example.AuthService.entites.Roles;
import com.example.AuthService.entites.Users;



public class CustomUserDetails extends Users implements UserDetails {

	private String username;
	
	private String password;
	
	Collection<? extends GrantedAuthority> authorities;
	
	
	
	public CustomUserDetails(Users byusername) {
		
		this.username = byusername.getUsername();
		this.password = byusername.getPassword();
		
	List<GrantedAuthority> authorities = new ArrayList<>();
		
	for(Roles role : byusername.getRoles()) {
		authorities.add(new SimpleGrantedAuthority(role.getName().toUpperCase()));
	}
	
		this.authorities = authorities;
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		// TODO Auto-generated method stub
		return authorities;
	}

	@Override
	public String getUsername() {
	    return this.username;
	}

	@Override
	public String getPassword() {
	    return this.password;
	}
	
}