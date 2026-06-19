package com.project.eppms.entity;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Employee {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	
	private int empId;
	private String empName;
	private String email;
	private String mobileNo;
	private double salary;
	private String designation;
	private LocalDate joiningDate;
	
	
	@ManyToOne
    @JoinColumn(name = "dept_id")
    private Department department;
	
	@OneToMany(mappedBy = "employee")
	private List<PerformanceReview> reviews;
	
	@ManyToMany
	@JoinTable(
			name = "employee_project",
	        joinColumns = @JoinColumn(name = "employee_id"),
	        inverseJoinColumns = @JoinColumn(name = "project_id")
	)
	private List<Project> projects;
	
	
	public Employee() {
		
	}


	public Employee(int empId, String empName, String email, String mobileNo, double salary, String designation,
			LocalDate joiningDate) {
	
		this.empId = empId;
		this.empName = empName;
		this.email = email;
		this.mobileNo = mobileNo;
		this.salary = salary;
		this.designation = designation;
		this.joiningDate = joiningDate;
	}


	public int getEmpId() {
		return empId;
	}


	public void setEmpId(int empId) {
		this.empId = empId;
	}


	public String getEmpName() {
		return empName;
	}


	public void setEmpName(String empName) {
		this.empName = empName;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getMobileNo() {
		return mobileNo;
	}


	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}


	public double getSalary() {
		return salary;
	}


	public void setSalary(double salary) {
		this.salary = salary;
	}


	public String getDesignation() {
		return designation;
	}


	public void setDesignation(String designation) {
		this.designation = designation;
	}


	public LocalDate getJoiningDate() {
		return joiningDate;
	}


	public void setJoiningDate(LocalDate joiningDate) {
		this.joiningDate = joiningDate;
	}
	
	public Department getDepartment() {
		return department;
	}
	
	public void setDepartment(Department department) {
		this.department = department;
	}
	
	public List<Project> getProjects() {
	    return projects;
	}

	public void setProjects(List<Project> projects) {
	    this.projects = projects;
	}


	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", email=" + email + ", mobileNo=" + mobileNo
				+ ", salary=" + salary + ", designation=" + designation + ", joiningDate=" + joiningDate + "]";
	}
	
	
	

}
