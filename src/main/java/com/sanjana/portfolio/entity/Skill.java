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
public class Skill extends BaseEntity{
	
	@Column(nullable = false)
	private String name;
	
	 @Column(nullable = false)
	private String category;  // Backend, Frontend, Database, Tools
}
