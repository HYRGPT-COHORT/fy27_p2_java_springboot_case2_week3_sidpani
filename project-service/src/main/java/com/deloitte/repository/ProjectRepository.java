package com.deloitte.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.deloitte.entity.Project;

import jakarta.transaction.Transactional;


@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
		
	/*@Modifying
	@Transactional
	@Query("UPDATE Project p SET " +
	       "p.projectName = :#{#project.projectName}, " +
	       "p.ownerId = :#{#project.ownerId}, " +
	       "p.projectStartDate = :#{#project.projectStartDate}, " +
	       "p.projectEndDate = :#{#project.projectEndDate} " +
	       "WHERE p.projectId = :#{#project.projectId}")
	int updateProject(Project project);*/
	
	@Modifying
	@Transactional
	@Query("DELETE FROM Project p WHERE p.projectId = :projectId")
	int deleteByProjectId(long projectId);
	
	List<Project> findByOwnerId(long ownerId);
	
	Project findByProjectName(String projectName);
	
}
