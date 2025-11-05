package com.springLogin.AuthApp.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springLogin.AuthApp.entity.User;

public interface UserRepo extends JpaRepository<User , Long>{
	Optional<User> findByEmail(String email);

}

