package com.project.eppms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.eppms.entity.Department;

public interface DepartmentRepo extends JpaRepository<Department, Integer>{

}
