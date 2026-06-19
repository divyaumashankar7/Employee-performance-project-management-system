package com.project.eppms.dto;

import java.time.LocalDate;
import jakarta.validation.constraints.NotBlank;

public class ProjectDTO {
	private Integer projectId;
	@NotBlank
	private String projectName;
	@NotBlank
	private String clientName;
	private LocalDate startDate;
	private LocalDate endDate;
	private String status;
	
	
    public ProjectDTO() {
		
	}


	public ProjectDTO(Integer projectId, String projectName, String clientName, LocalDate startDate, LocalDate endDate,
			String status) {
		
		this.projectId = projectId;
		this.projectName = projectName;
		this.clientName = clientName;
		this.startDate = startDate;
		this.endDate = endDate;
		this.status = status;
	}


	public Integer getProjectId() {
		return projectId;
	}


	public void setProjectId(Integer projectId) {
		this.projectId = projectId;
	}


	public String getProjectName() {
		return projectName;
	}


	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}


	public String getClientName() {
		return clientName;
	}


	public void setClientName(String clientName) {
		this.clientName = clientName;
	}


	public LocalDate getStartDate() {
		return startDate;
	}


	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}


	public LocalDate getEndDate() {
		return endDate;
	}


	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}


	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}


	@Override
	public String toString() {
		return "Project [projectId=" + projectId + ", projectName=" + projectName + ", clientName=" + clientName
				+ ", startDate=" + startDate + ", endDate=" + endDate + ", status=" + status + "]";
	}

}
