package com.sanjana.portfolio.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sanjana.portfolio.entity.User;

public interface UserRepository extends JpaRepository<User, Long>{
	
	
	//optional- prevents NullPointerexception
	Optional<User> findByUsername(String username);
}
