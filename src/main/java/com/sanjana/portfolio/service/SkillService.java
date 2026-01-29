package com.sanjana.portfolio.service;

import java.util.List;

import com.sanjana.portfolio.entity.Skill;

public interface SkillService {
	
	 List<Skill> getAllSkills();

	  Skill addSkill(Skill skill);

	  void deleteSkill(Long id);
}
