package com.example.AuthService.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.AuthService.entites.Users;



@Repository
public interface UserRepository extends CrudRepository<Users, String> {
	
	public Users findByUsername(String username);
}