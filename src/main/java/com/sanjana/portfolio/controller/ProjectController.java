package com.sanjana.portfolio.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sanjana.portfolio.entity.Project;
import com.sanjana.portfolio.service.ProjectService;

@RestController
@RequestMapping("/api/projects")
@CrossOrigin(origins = "*")
public class ProjectController {
	
		@Autowired
	    private ProjectService projectService;

	    @GetMapping
	    public ResponseEntity<List<Project>> getProjects() {
	        return ResponseEntity.ok(projectService.getAllProjects());
	    }
}
