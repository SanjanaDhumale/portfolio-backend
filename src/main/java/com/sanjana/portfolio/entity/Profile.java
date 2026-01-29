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
public class Profile extends BaseEntity{
	
	private String name;
	private String title;
	
	@Column(length = 1000)
	private String summary;
	
	private String email;
	private String github;
	private String linkedin;
}
