package com.example.demo.exception;

public class TaskNotFoundException extends RuntimeException{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public TaskNotFoundException(String id) {
		super("No se encontro la id: " + id);
	}
}
