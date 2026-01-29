package com.sanjana.portfolio.service;

import com.sanjana.portfolio.entity.Profile;

public interface ProfileService {
	
	Profile getProfile();
	
	Profile saveOrUpdate(Profile profile);
}
