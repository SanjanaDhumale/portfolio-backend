package com.sanjana.portfolio.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.Getter;
import lombok.Setter;

@MappedSuperclass   //<- it means this class is NOT a table itself but its fields will be inherited by child entity classes
@Getter
@Setter
public abstract class BaseEntity {  //abstract means object cannot be created for this class, it is extended by other entity classes. This is base/common class for all entities
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)  //MySQL auto-increment, DB controls the ID value
	private Long id;  //Long is used instead of long because it allows null before persistence. JPA prefers wrapper classes
	
	//LocalDateTime = used to store date and time without timezone
	
	@Column(updatable = false)  //once the value is set, it cannot be updated . even if we update the entity, hibernate will ignore this field
	private LocalDateTime createdAt;  //stores date and time when record was created
	
	private LocalDateTime updatedAt;  //stores the last updated time of the record, this field will change whenever data is updated
	
	@PrePersist  //This method runs automatically before INSERT, Called only once when the entity is first saved
	private void onCreate() {
		this.createdAt = LocalDateTime.now();
		this.updatedAt = LocalDateTime.now();
	}
	
	@PreUpdate  //Runs automatically before UPDATE, Triggered whenever entity data changes
	protected void onUpdate() {  //protected → accessible by child classes, Called before updating an existing record
		this.updatedAt = LocalDateTime.now();
	}
}
