package com.sanjana.portfolio.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Project extends BaseEntity{
	
	private String title;
	
	@Column(length = 1500)
	private String description;
	
	private String techStack;
	private String githubLink;
	private String liveLink;
}
