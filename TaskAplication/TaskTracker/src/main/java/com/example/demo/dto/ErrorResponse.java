package com.example.demo.dto;

import java.time.LocalDateTime;

public class ErrorResponse {
	private int Status;
	private String error;
	private String message;
	private LocalDateTime timestamp;
	
	public ErrorResponse(int status, String error, String message, LocalDateTime timestamp) {
		super();
		Status = status;
		this.error = error;
		this.message = message;
		this.timestamp = timestamp;
	}
	
	public int getStatus() {
		return Status;
	}
	public void setStatus(int status) {
		Status = status;
	}
	public String getError() {
		return error;
	}
	public void setError(String error) {
		this.error = error;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public LocalDateTime getTimestamp() {
		return timestamp;
	}
	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}
	
	
}
