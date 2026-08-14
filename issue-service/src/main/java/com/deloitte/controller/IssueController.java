package com.deloitte.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.entity.Issue;
import com.deloitte.service.IssueService;

@RestController
@RequestMapping("/api/issues")
public class IssueController {

	@Autowired
	IssueService issueService;

	@GetMapping("/{issueId}")
	public ResponseEntity<Issue> viewIssueById(long issueId) {
		return ResponseEntity.ok(issueService.getIssueById(issueId));
	}

	@PutMapping("/{issueId}")
	public ResponseEntity<Issue> updateIssueById(@PathVariable long issueId, Issue issue) {
		issue.setIssueId(issueId);
		return ResponseEntity.ok(issueService.updateIssue(issue));
	}

	@GetMapping("")
	public ResponseEntity<List<Issue>> viewAllIssue() {
		return ResponseEntity.ok(issueService.getAllIssues());
	}

	@PostMapping("")
	public ResponseEntity<Issue> createIssue(Issue issue) {
		return ResponseEntity.status(HttpStatus.CREATED).body(issueService.createIssue(issue));
	}

	@GetMapping("/project/{projectId}")
	public ResponseEntity<List<Issue>> getByProjectId(@PathVariable long projectId) {
		return ResponseEntity.ok(issueService.findByProjectId(projectId));
	}

	// GET /api/issues/owner/{ownerId}
	@GetMapping("/owner/{ownerId}")
	public ResponseEntity<List<Issue>> getByOwnerId(@PathVariable long ownerId) {
		return ResponseEntity.ok(issueService.findByOwnerId(ownerId));
	}

	// GET /api/issues/assignee/{assigneeId}
	@GetMapping("/assignee/{assigneeId}")
	public ResponseEntity<List<Issue>> getByAssigneeId(@PathVariable long assigneeId) {
		return ResponseEntity.ok(issueService.findByAssigneeId(assigneeId));
	}

}
