package com.example.demo;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(originPatterns = "http://localhost:*")
public class ProjectController {

	private final ProjectRepository repository;

	public ProjectController(ProjectRepository repository) {
		super();
		this.repository = repository;
	}
	
	@GetMapping("/projects")
	List<Project> all(){
		return repository.findAll();
	}
	
	@GetMapping("/projects/{id}")
	Optional<Project> oneProject(@PathVariable Long id) {
		return repository.findById(id);
	}
	
	@PostMapping("/projects")
	Project insert(@RequestBody Project newProject) {
		return repository.save(newProject);
	}
	
	@PutMapping("/projects/{id}")
	Optional<Project> update(@RequestBody Project newProject, @PathVariable Long id) {
		return repository.findById(id)
				.map(project -> {
					project.setProjectName(newProject.getProjectName());
					project.setProjectDescription(newProject.getProjectDescription());
					return repository.save(project);
				});
	}
	
	@DeleteMapping("/projects/{id}")
	void delete(@PathVariable Long id) {
		repository.deleteById(id);
	}
}
