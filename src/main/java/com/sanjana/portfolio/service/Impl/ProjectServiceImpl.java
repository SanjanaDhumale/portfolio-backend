package com.sanjana.portfolio.service.Impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sanjana.portfolio.entity.Project;
import com.sanjana.portfolio.repository.ProjectRepository;
import com.sanjana.portfolio.service.ProjectService;

@Service
public class ProjectServiceImpl implements ProjectService{

	@Autowired
	private ProjectRepository projectRepository;
	
	@Override
	public List<Project> getAllProjects() {
		return projectRepository.findAll();
	}

	@Override
	public Project addProject(Project project) {
		return projectRepository.save(project);
	}

	@Override
	public Project updateProject(Long id, Project project) {
		 Project existing = projectRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Project not found"));

	        existing.setTitle(project.getTitle());
	        existing.setDescription(project.getDescription());
	        existing.setTechStack(project.getTechStack());
	        existing.setGithubLink(project.getGithubLink());
	        existing.setLiveLink(project.getLiveLink());

	        return projectRepository.save(existing);
	}

	@Override
	public void deleteProject(Long id) {
		projectRepository.deleteById(id);
	}

}
