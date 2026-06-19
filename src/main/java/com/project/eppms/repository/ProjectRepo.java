package com.project.eppms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.eppms.entity.Project;

public interface ProjectRepo extends JpaRepository<Project, Integer>{
	List<Project> findByStatus(String status);

}
