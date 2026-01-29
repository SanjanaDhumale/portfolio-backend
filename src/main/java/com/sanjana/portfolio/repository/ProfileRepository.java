package com.sanjana.portfolio.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sanjana.portfolio.entity.Profile;

public interface ProfileRepository extends JpaRepository<Profile, Long>{
	
}
