package com.deloitte.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.deloitte.entity.Issue;

@Repository
public interface IssueRepository extends JpaRepository<Issue, Long>{

	public List<Issue> findByIssueProject(long issueProject);
	public List<Issue> findByIssueCreatedBy(long issueCreatedBy);
	public List<Issue> findByIssueAssignee(long issueAssignee);
	
}
