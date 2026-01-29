package com.sanjana.portfolio.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sanjana.portfolio.entity.Project;

public interface ProjectRepository extends JpaRepository<Project, Long>{

}
