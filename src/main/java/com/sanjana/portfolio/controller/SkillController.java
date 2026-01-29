package com.sanjana.portfolio.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sanjana.portfolio.entity.Skill;
import com.sanjana.portfolio.service.SkillService;

@RestController
@RequestMapping("/api/skills")
@CrossOrigin(origins = "*")
public class SkillController {
	
	 @Autowired
      private SkillService skillService;

	  @GetMapping
	  public ResponseEntity<List<Skill>> getSkills() {
	       return ResponseEntity.ok(skillService.getAllSkills());
   }
}
