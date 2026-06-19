package com.project.eppms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class DepartmentDTO {
	private Integer deptId;
	@NotBlank
	private String deptName;
	@NotBlank
	private String location;
	@Positive
	private double budget;
	
	 public DepartmentDTO() {
	}

	public DepartmentDTO(Integer deptId, String deptName, String location, double budget) {
	
		this.deptId = deptId;
		this.deptName = deptName;
		this.location = location;
		this.budget = budget;
	}

	public Integer getDeptId() {
		return deptId;
	}

	public void setDeptId(Integer deptId) {
		this.deptId = deptId;
	}

	public String getDeptName() {
		return deptName;
	}

	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public double getBudget() {
		return budget;
	}

	public void setBudget(double budget) {
		this.budget = budget;
	}

	@Override
	public String toString() {
		return "Department [deptId=" + deptId + ", deptName=" + deptName + ", location=" + location + ", budget="
				+ budget + "]";
	}

}
