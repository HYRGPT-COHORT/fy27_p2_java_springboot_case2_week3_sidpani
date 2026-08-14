package com.deloitte.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deloitte.entity.Issue;
import com.deloitte.exception.IssueNotFoundException;
import com.deloitte.repository.IssueRepository;

@Service
public class IssueServiceImpl implements IssueService {

	@Autowired
	IssueRepository issueRepository;

	@Override
	public Issue getIssueById(long issueId) {
		// TODO Auto-generated method stub
		Issue issue = issueRepository.findById(issueId).orElse(null);
		if (issue != null) {
			return issue;
		} else
			throw new IssueNotFoundException("Issue ID: " + issueId + " not found!");
	}

	@Override
	public List<Issue> getAllIssues() {
		// TODO Auto-generated method stub
		return issueRepository.findAll();
	}

	@Override
	public Issue createIssue(Issue issue) {
		// TODO Auto-generated method stub
		return issueRepository.save(issue);
	}

	@Override
	public Issue updateIssue(Issue issue) {
		// TODO Auto-generated method stub
		Issue existing = issueRepository.findById(issue.getIssueId()).orElse(null);
		if (existing != null) {
			existing.setIssueSummary(issue.getIssueSummary());
			existing.setIssueDescription(issue.getIssueDescription());
			existing.setIssuePriority(issue.getIssuePriority());
			existing.setIssueStatus(issue.getIssueStatus());
			existing.setIssueAssignee(issue.getIssueAssignee());
			existing.setIssueSprint(issue.getIssueSprint());
			existing.setIssueStoryPoint(issue.getIssueStoryPoint());
			existing.setIssueTags(issue.getIssueTags());
			existing.setIssueType(issue.getIssueType());

			// server owns these — ignore whatever the client sent
			existing.setIssueLastUpdated(java.time.LocalDate.now());
			// created_on and created_by: never touched → preserved automatically

			return issueRepository.save(existing);
		} else
			throw new IssueNotFoundException("Issue ID: " + issue.getIssueId() + " not found!");

	}

	@Override
	public List<Issue> findByProjectId(long projectId) {
		// TODO Auto-generated method stub
		List<Issue> issue = issueRepository.findByIssueProject(projectId);
		/*if (!issue.isEmpty()) {
			return issue;
		} else throw new IssueNotFoundException("Issue not found for Project ID: " + projectId);*/
		return issue;
	}

	@Override
	public List<Issue> findByOwnerId(long ownerId) {
		// TODO Auto-generated method stub
		List<Issue> issue = issueRepository.findByIssueCreatedBy(ownerId);
		/*if (!issue.isEmpty()) {
			return issue;
		} else throw new IssueNotFoundException("Issue not found for the project owner with User ID: " + ownerId);*/
		return issue;
	}

	@Override
	public List<Issue> findByAssigneeId(long assigneeId) {
		// TODO Auto-generated method stub
		List<Issue> issue = issueRepository.findByIssueAssignee(assigneeId);
		/*if (!issue.isEmpty()) {
			return issue;
		} else throw new IssueNotFoundException("Issue not found for the assignee with User ID: " + assigneeId);*/
		return issue;
	}

}
