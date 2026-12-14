package com.example.demo.dto;

import java.time.LocalDateTime;

public class TaskResponse {

	private String id;
	private String title;
	private boolean completed;
	private LocalDateTime createdAt;
	
	public TaskResponse(String id, String title, boolean completed, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.title = title;
		this.completed = completed;
		this.createdAt = createdAt;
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

	public boolean isCompleted() {
		return completed;
	}

	public void setCompleted(boolean completed) {
		this.completed = completed;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	
	
}
