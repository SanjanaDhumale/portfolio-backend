package com.sanjana.portfolio.service.Impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sanjana.portfolio.entity.Profile;
import com.sanjana.portfolio.repository.ProfileRepository;
import com.sanjana.portfolio.service.ProfileService;

@Service
public class ProfileServiceImpl implements ProfileService{
	
	@Autowired
	private ProfileRepository profileRepository;
	 
	@Override
	public Profile getProfile() {
		 List<Profile> profiles = profileRepository.findAll();
	      return profiles.isEmpty() ? null : profiles.get(0);
	}

	@Override
	public Profile saveOrUpdate(Profile profile) {
		return profileRepository.save(profile);
	}

}
