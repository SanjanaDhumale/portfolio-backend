package com.sanjana.portfolio.entity;

import java.time.LocalDate;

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
public class Experience extends BaseEntity{
	
	private String company;
	private String role;
	
	private LocalDate startDate;
	private LocalDate endDate;
	
	@Column(length = 1200)
	private String description;
}
