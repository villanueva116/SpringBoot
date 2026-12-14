package com.example.demo.model;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Task {
	@Id
	private String id;
	private String title;
	private boolean completed;
	private LocalDateTime createdAt;
	
	
	protected Task() {
		
	}
	
	public Task(String title) {
		super();
		this.id = UUID.randomUUID().toString();
		this.title = title;
		this.completed = false;
		this.createdAt = LocalDateTime.now();
	}

	
	
	public String getId() {
		return id;
	}



	public void setId(String id) {
		this.id = id;
	}



	public String getTitle() {
		return title;
	}



	public void setTitle(String title) {
		this.title = title;
	}



	public LocalDateTime getCreatedAt() {
		return createdAt;
	}



	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}



	public boolean isCompleted() {
		return this.completed;
	}
	
	public void complete() {
		this.completed = true;
	}
}
