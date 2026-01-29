package com.sanjana.portfolio.service;

import java.util.List;

import com.sanjana.portfolio.entity.Project;

public interface ProjectService {
	
	List<Project> getAllProjects();

    Project addProject(Project project);

    Project updateProject(Long id, Project project);

    void deleteProject(Long id);
}
