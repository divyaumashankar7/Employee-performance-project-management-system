package com.project.eppms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.eppms.entity.Employee;


public interface EmployeeRepo extends JpaRepository<Employee, Integer> {
	
	List<Employee> findByEmpName(String  empName );
	
	List<Employee> findByDesignation(String designation);
	
	List<Employee> findByEmpNameAndSalary(String empName, Double salary);
	
	List<Employee> findBySalaryGreaterThan(double salary );
	
	List<Employee> findBySalaryBetween(double salary1, double salary2);
	
	List<Employee> findByDepartmentDeptName(String deptName );
	
	

}
