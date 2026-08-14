package com.deloitte.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deloitte.dto.IssueDto;
import com.deloitte.entity.Project;
import com.deloitte.exception.ProjectNotFoundException;
import com.deloitte.feign.IssueFeign;
import com.deloitte.repository.ProjectRepository;

@Service
public class ProjectServiceImpl implements ProjectService {

	@Autowired
	private ProjectRepository projectRepository;
	
	@Autowired
	private IssueFeign issueFeign;

	@Override
	public Project viewByProjectId(long projectId) {
		// TODO Auto-generated method stub
		Project project = projectRepository.findById(projectId).orElse(null);
		if (project != null) {
			return project;
		} else
			throw new ProjectNotFoundException("Project ID: " + projectId + " not found!");
	}

	@Override
	public Project updateByProjectId(Project project) {
		// TODO Auto-generated method stub
		Project savedProject = projectRepository.findById(project.getProjectId()).orElse(null);
		if (savedProject != null) {
			savedProject.setProjectEndDate(project.getProjectEndDate());
			savedProject.setProjectName(project.getProjectName());
			savedProject.setOwnerId(project.getOwnerId());
			return projectRepository.save(savedProject);
		} else
			throw new ProjectNotFoundException("Project ID: " + project.getProjectId() + " not found!");
	}

	@Override
	public String deleteByProjectId(long projectId) {
		// TODO Auto-generated method stub
		int rowsAffected = projectRepository.deleteByProjectId(projectId);
		if (rowsAffected > 0) {
			return "Project Successfully Deleted!";
		} else
			return "Project could not be deleted!";
	}

	@Override
	public List<Project> viewAllProjects() {
		// TODO Auto-generated method stub
		return projectRepository.findAll();
	}

	@Override
	public Project newProject(Project project) {
		// TODO Auto-generated method stub
		return projectRepository.save(project);
	}

	@Override
	public List<Project> findByOwnerId(long ownerId) {
		// TODO Auto-generated method stub
		return projectRepository.findByOwnerId(ownerId);
	}

	@Override
	public List<IssueDto> getIssuesByProjectId(long projectId) {
		// validate the user exists locally before the cross-service call
		Project project = projectRepository.findById(projectId).orElse(null);
		if (project != null) {
			return issueFeign.findByProjectId(projectId);
		} else
			throw new ProjectNotFoundException("Project not found with ID: " + projectId);

	}

	@Override
	public List<IssueDto> getIssuesByProjectName(String projectName) {
		// resolve username -> user_id from user-service's own table
		Project project = projectRepository.findByProjectName(projectName);
		if (project != null) {
			return issueFeign.findByProjectId(project.getProjectId());
		} else
			throw new ProjectNotFoundException("Project not found with name: " + projectName);
	}

}
