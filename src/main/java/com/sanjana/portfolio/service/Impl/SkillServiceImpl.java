package com.sanjana.portfolio.service.Impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sanjana.portfolio.entity.Skill;
import com.sanjana.portfolio.repository.SkillRepository;
import com.sanjana.portfolio.service.SkillService;

@Service
public class SkillServiceImpl implements SkillService{

	@Autowired
	private SkillRepository skillRepository;
	
	@Override
	public List<Skill> getAllSkills() {
		return skillRepository.findAll();
	}

	@Override
	public Skill addSkill(Skill skill) {
		return skillRepository.save(skill);
	}

	@Override
	public void deleteSkill(Long id) {
		skillRepository.deleteById(id);
	}

}
