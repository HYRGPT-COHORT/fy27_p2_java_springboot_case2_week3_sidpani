package com.deloitte.service;

import java.util.List;

import com.deloitte.entity.Issue;

public interface IssueService {
	
	Issue getIssueById(long issueId); // GET /api/issues/{id}

	List<Issue> getAllIssues(); // GET /api/issues

	Issue createIssue(Issue issue); // POST /api/issues

	Issue updateIssue(Issue issue); // PUT /api/issues/{id}
	
	List<Issue> findByProjectId(long projectId);
	
	List<Issue> findByOwnerId(long ownerId);
	
	List<Issue> findByAssigneeId(long assigneeId);
}
