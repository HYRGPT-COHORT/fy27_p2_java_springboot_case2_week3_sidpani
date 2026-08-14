package com.deloitte.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class IssueDto {

	private Long issueId;
	private Long issueAssignee;
	private Long issueCreatedBy;
	private Long issueProject;
	private String issueSummary;
	private String issueDescription;
	private String issueStatus; // ENUM serialized as String
	private String issuePriority; // ENUM serialized as String
	private String issueType; // ENUM serialized as String
	private String issueSprint;
	private Integer issueStoryPoint;
	private String issueTags;
	private LocalDate issueCreatedOn;
	private LocalDate issueLastUpdated;

}
