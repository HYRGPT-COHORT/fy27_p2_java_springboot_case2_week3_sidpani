package com.deloitte.service;

import java.util.List;

import com.deloitte.dto.IssueDto;
import com.deloitte.entity.Project;

public interface ProjectService {
	
	Project viewByProjectId(long projectId);
	Project updateByProjectId(Project project);
	String deleteByProjectId(long projectId);
	List<Project> viewAllProjects();
	Project newProject(Project project);
	List<Project> findByOwnerId(long ownerId);
	List<IssueDto> getIssuesByProjectId(long projectId);
    List<IssueDto> getIssuesByProjectName(String projectName);
}
