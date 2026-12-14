package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dto.CreateTaskRequest;
import com.example.demo.dto.TaskResponse;
import com.example.demo.exception.TaskNotFoundException;
import com.example.demo.model.Task;
import com.example.demo.repository.TaskRepository;

@Service
public class TaskService {

	private final TaskRepository taskRepository;
	
	public TaskService(TaskRepository taskRepository) {
		this.taskRepository = taskRepository;
	}
	
	public TaskResponse create(CreateTaskRequest taskRequest) {
		Task task = new Task(taskRequest.getTitle().trim());
		return toResponse(taskRepository.save(task));
	}
	
	public List<TaskResponse> findAll(){
		return taskRepository.findAll().stream()
				.map(this::toResponse)
				.toList();
	}
	
	public TaskResponse findById(String id) {
	    Task task = taskRepository.findById(id)
	            .orElseThrow(() -> new TaskNotFoundException(id));
	    return toResponse(task);
	}
	
	public TaskResponse complete(String id) {
		Task task = taskRepository.findById(id)
				.orElseThrow(() -> new TaskNotFoundException(id));
		task.complete();
		return toResponse(taskRepository.save(task));
	}
	
	public void delete(String id) {
		if(!taskRepository.existsById(id)) {
			throw new TaskNotFoundException(id);
		} else {
			taskRepository.deleteById(id);
		}
	}
	
	private TaskResponse toResponse(Task task) {
		return new TaskResponse(task.getId(), task.getTitle(), task.isCompleted(), task.getCreatedAt());
	}
}
