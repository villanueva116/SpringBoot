package com.example.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.CreateTaskRequest;
import com.example.demo.dto.TaskResponse;
import com.example.demo.service.TaskService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

	TaskService taskService;
	
	public TaskController(TaskService taskService) {
		this.taskService = taskService;
	}
	
	@GetMapping
	public ResponseEntity<List<TaskResponse>> findAll(){
		return ResponseEntity.ok(taskService.findAll());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<TaskResponse> findById(@PathVariable String id){
		return ResponseEntity.ok(taskService.findById(id));
	}
	
	@PostMapping
	public ResponseEntity<TaskResponse> create(@Valid @RequestBody CreateTaskRequest request){
		return ResponseEntity.status(HttpStatus.CREATED).body(taskService.create(request));
	}
	
	@PatchMapping("/{id}/complete")
	public ResponseEntity<TaskResponse> complete(@PathVariable String id){
		return ResponseEntity.ok(taskService.complete(id));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<TaskResponse> delete(@PathVariable String id){
		taskService.delete(id);
		return ResponseEntity.noContent().build();
	}
	
}
