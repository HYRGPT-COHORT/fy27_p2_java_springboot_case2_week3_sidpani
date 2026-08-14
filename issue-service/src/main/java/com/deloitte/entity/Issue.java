package com.deloitte.entity;

import java.time.LocalDate;

import com.deloitte.enums.Priority;
import com.deloitte.enums.Status;
import com.deloitte.enums.Type;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.TableGenerator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "issues")
public class Issue {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = "issue_gen")
	@TableGenerator(name = "issue_gen", table = "issue_id_gen",
			pkColumnName = "gen_name", valueColumnName = "gen_val",
			pkColumnValue = "issue_id", initialValue = 0, allocationSize = 1)
	@Column(name = "issue_id")
	private long issueId;

	@Column(name = "issue_summary", nullable = false, length = 255)
	private String issueSummary;

	@Column(name = "issue_description", length = 255)
	private String issueDescription;

	// Logical FK to project.id (Project Service owns it)
	@Column(name = "issue_project", nullable = false)
	private long issueProject;

	// Logical FK to user.user_id — the user working on the issue
	@Column(name = "issue_assignee")
	private long issueAssignee;

	// Logical FK to user.user_id — the user who created the issue
	@Column(name = "issue_created_by", nullable = false)
	private long issueCreatedBy;

	// ENUM column in DB; STRING mapping is safe against reordering constants
	@Enumerated(EnumType.STRING)
	@Column(name = "issue_priority", nullable = false)
	private Priority issuePriority;

	@Enumerated(EnumType.STRING)
	@Column(name = "issue_status", nullable = false)
	private Status issueStatus;

	@Enumerated(EnumType.STRING)
	@Column(name = "issue_type", nullable = false)
	private Type issueType;

	@Column(name = "issue_created_on")
	private LocalDate issueCreatedOn;

	@Column(name = "issue_last_updated")
	private LocalDate issueLastUpdated;

	@Column(name = "issue_sprint", length = 255)
	private String issueSprint;

	@Column(name = "issue_story_point")
	private int issueStoryPoint;

	@Column(name = "issue_tags", length = 255)
	private String issueTags;

	
}
