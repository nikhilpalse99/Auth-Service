package com.example.AuthService.service;

import java.util.HashSet;
import java.util.Objects;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.AuthService.entites.Users;
import com.example.AuthService.model.UserInfoDto;
import com.example.AuthService.repository.UserRepository;

import lombok.AllArgsConstructor;
import lombok.Data;


@Component
@AllArgsConstructor
@Data
public class UserDetailsServiceImpl implements UserDetailsService{

	@Autowired
	UserRepository userRepository;
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		 Users user = userRepository.findByUsername(username);
		if(user == null) {
			throw new UsernameNotFoundException("Cound not found user!");
		}
		
		return new CustomUserDetails(user);
	}
	
	public Users checkIfUserAlreadyExist(UserInfoDto userInfoDto) {
		return userRepository.findByUsername(userInfoDto.getUsername());
	}
	
	public boolean signupUser(UserInfoDto userInfoDto) {
		
		//check/ validate email and password using config class
		
		userInfoDto.setPassword(passwordEncoder.encode(userInfoDto.getPassword()));
		if(Objects.nonNull(checkIfUserAlreadyExist(userInfoDto))) {
			return false;
		}
		String userId = UUID.randomUUID().toString();
		userRepository.save(new Users(userId, userInfoDto.getUsername(), userInfoDto.getPassword(), new HashSet<>()));
		return true;
	}
	
	

}
