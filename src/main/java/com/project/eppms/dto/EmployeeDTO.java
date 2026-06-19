package com.project.eppms.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public class EmployeeDTO {
	private Integer empId;
	@NotBlank(message="Employee name cannot be empty")
	private String empName;
	@Email(message="Invalid email")
	private String email;
	@Pattern(regexp = "^[0-9]{10}$",
            message = "Mobile number must contain 10 digits")
	private String mobileNo;
	@Positive(message="Salary must be positive")
	private double salary;
	@NotBlank
	private String designation;
	private LocalDate joiningDate;
	private int dept_id;
	
	
    public EmployeeDTO() {
		
	}


	public EmployeeDTO(Integer empId, String empName, String email, String mobileNo, double salary, String designation,
			LocalDate joiningDate) {
	
		this.empId = empId;
		this.empName = empName;
		this.email = email;
		this.mobileNo = mobileNo;
		this.salary = salary;
		this.designation = designation;
		this.joiningDate = joiningDate;
	}


	public Integer getEmpId() {
		return empId;
	}


	public void setEmpId(Integer empId) {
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
	
	public int getDept_id() {
		return dept_id;
	}
	
	public void setDept_id(int dept_id) {
		this.dept_id=dept_id;
	}


	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", email=" + email + ", mobileNo=" + mobileNo
				+ ", salary=" + salary + ", designation=" + designation + ", joiningDate=" + joiningDate + "]";
	}

}
