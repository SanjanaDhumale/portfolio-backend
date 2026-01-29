package com.sanjana.portfolio.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sanjana.portfolio.entity.Experience;
import com.sanjana.portfolio.service.ExperienceService;

@RestController
@RequestMapping("/api/experience")
@CrossOrigin(origins = "*")
public class ExperienceController {
	
	 	@Autowired
	    private ExperienceService experienceService;

	    @GetMapping
	    public ResponseEntity<List<Experience>> getExperience() {
	        return ResponseEntity.ok(experienceService.getAllExperience());
	    }
}
