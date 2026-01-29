package com.sanjana.portfolio.service.Impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sanjana.portfolio.entity.Experience;
import com.sanjana.portfolio.repository.ExperienceRepository;
import com.sanjana.portfolio.service.ExperienceService;

@Service
public class ExperienceServiceImpl implements ExperienceService {

	@Autowired
	private ExperienceRepository experienceRepository;
	
	@Override
	public List<Experience> getAllExperience() {
		return experienceRepository.findAll();
	}

	@Override
	public Experience addExperience(Experience experience) {
		return experienceRepository.save(experience);
	}

	@Override
	public void deleteExperience(Long id) {
		experienceRepository.deleteById(id);
	}

}
