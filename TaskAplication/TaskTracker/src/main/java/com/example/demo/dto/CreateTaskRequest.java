package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;

public class CreateTaskRequest {

	@NotBlank(message = "Requiere de un titulo")
	private String title;

	public CreateTaskRequest(String title) {
		super();
		this.title = title;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}
	
	
}
