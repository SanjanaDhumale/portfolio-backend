package com.sanjana.portfolio.service;

import java.util.List;

import com.sanjana.portfolio.entity.Experience;

public interface ExperienceService {
	
	 List<Experience> getAllExperience();

	  Experience addExperience(Experience experience);

	  void deleteExperience(Long id);
}
