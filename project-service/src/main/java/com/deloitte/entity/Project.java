package com.deloitte.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@Table(name = "projects")
public class Project {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = "project_gen")
	@TableGenerator(name = "project_gen", table = "project_id_gen", pkColumnName = "gen_name", valueColumnName = "gen_val", pkColumnValue = "project_id", initialValue = 2026000, allocationSize = 1)
	private long projectId;
	@Column(name = "owner_id", nullable = false, length = 50)
	private long ownerId; // userId of project owner
	@Column(name = "project_name", nullable = false, length = 50)
	private String projectName;
	@Column(name = "project_start_date", nullable = false, length = 50)
	private LocalDate projectStartDate;
	@Column(name = "project_end_date", nullable = false, length = 50)
	private LocalDate projectEndDate;

}
