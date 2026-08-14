package com.deloitte.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.dto.IssueDto;
import com.deloitte.entity.Project;
import com.deloitte.service.ProjectService;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

	
	@Autowired
	ProjectService projectService;
	
	@GetMapping("/{projectId}")
	public ResponseEntity<Project> viewProjectById(@PathVariable long projectId) {
		Project savedProject = projectService.viewByProjectId(projectId);
		if(savedProject != null) {
			return ResponseEntity.ok(savedProject);
		} else return ResponseEntity.noContent().build();
	}
	
	@PutMapping("/{projectId}")
	public ResponseEntity<Project> updateProject(@PathVariable long projectId, Project projectDetails) {
	    // Ensure the body object uses the correct target ID from the path
	    projectDetails.setProjectId(projectId);
	    
	    Project savedProject = projectService.updateByProjectId(projectDetails);
	    
	    if (savedProject != null) {
	        return ResponseEntity.ok(savedProject);
	    } else {
	        return ResponseEntity.notFound().build(); 
	    }
	}
	
	@DeleteMapping("/{projectId}")
	public ResponseEntity<String> deleteProject(@PathVariable long projectId) {
	    String projectServiceMessage = projectService.deleteByProjectId(projectId);
	    
	    if (!projectServiceMessage.isBlank()) {
	        return ResponseEntity.ok(projectServiceMessage);
	    } else {
	        return ResponseEntity.notFound().build();
	    }
	}
	
	@GetMapping("")
	public ResponseEntity<List<Project>> viewAllProjects(){
		List<Project> projects = projectService.viewAllProjects();
		if(projects.isEmpty()) {
			return ResponseEntity.noContent().build();
		} else return ResponseEntity.ok(projects);
	}
	
	@PostMapping("")
	public ResponseEntity<Project> createProject(Project project){
		return ResponseEntity.status(HttpStatus.CREATED).body(projectService.newProject(project));
	}
	
	@GetMapping("/owner/{ownerId}")
	public ResponseEntity<List<Project>> findProjectByOwnerId(@PathVariable long ownerId){
		List<Project> projects = projectService.findByOwnerId(ownerId);
		if(projects.isEmpty()) {
			return ResponseEntity.noContent().build();
		} else return ResponseEntity.ok(projects);
	}

	@GetMapping("/{projectId}/issues")
	public ResponseEntity<List<IssueDto>> getIssuesByProjectId(@PathVariable long projectId) {
		return ResponseEntity.ok(projectService.getIssuesByProjectId(projectId));
	}

	// GET /api/users/username/{userName}/issues
	@GetMapping("/projectName/{projectName}/issues")
	public ResponseEntity<List<IssueDto>> getIssuesByProjectName(@PathVariable String projectName) {
		return ResponseEntity.ok(projectService.getIssuesByProjectName(projectName));
	}
	
	
}
