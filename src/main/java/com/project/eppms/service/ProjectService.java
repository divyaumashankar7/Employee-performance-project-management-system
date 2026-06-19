package com.project.eppms.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.eppms.dto.ProjectDTO;
import com.project.eppms.entity.Project;
import com.project.eppms.exceptionhandling.ProjectNotFoundException;
import com.project.eppms.repository.EmployeeRepo;
import com.project.eppms.repository.ProjectRepo;

@Service
public class ProjectService {
	
	@Autowired
	ProjectRepo repo;
	
	@Autowired
	EmployeeRepo repo2;

	public ProjectDTO createProject(ProjectDTO proj) {
		System.out.println("calling repository");
		Project pro = convertDtoToEntity(proj);
		Project pr = repo.save(pro);
		
		return convertEntityToDto(pr);
	}
 
	private ProjectDTO convertEntityToDto(Project pr) {
		ProjectDTO p2 =new ProjectDTO();
		p2.setProjectName(pr.getProjectName());
		p2.setClientName(pr.getClientName());
		p2.setStartDate(pr.getStartDate());
		p2.setEndDate(pr.getEndDate());
		p2.setStatus(pr.getStatus());
		return p2;
	}

	private Project convertDtoToEntity(ProjectDTO proj) {
		Project p = new Project();
		p.setProjectName(proj.getProjectName());
		p.setClientName(proj.getClientName());
		p.setStartDate(proj.getStartDate());
		p.setEndDate(proj.getEndDate());
		p.setStatus(proj.getStatus());
		return p;
	}

	public List<Project> getAllProject() {
		return repo.findAll();
	}

	public Optional<Project> getProjectById(int id) {
		Optional<Project> op = repo.findById(id);
		if(op.isEmpty()) {
			throw new ProjectNotFoundException("Project with id "+id +" not found");
		}
		return repo.findById(id);
	}

	public ProjectDTO updateProject(int id, ProjectDTO pro) {
		Optional<Project> op = repo.findById(id);
		if(op.isPresent()) {
			Project p = op.get();
			p.setProjectName(pro.getProjectName());
			p.setClientName(pro.getClientName());
			p.setStartDate(pro.getStartDate());
			p.setEndDate(pro.getEndDate());
			p.setStatus(pro.getStatus());
			Project updated = repo.save(p);
			return convertEntityToDto(updated);
		}
		
		return null;
	}

	public String deleteProject(int id) {
		System.out.println("delete by ID service layer called.......");
		Optional<Project> entity = repo.findById(id);
		if(entity.isPresent()) {
			System.out.println(entity.get());
			repo.deleteById(id);
			return "deleted successfully";
			
		}else {
			return "Project not found";
		}
		
	}
	
	public List<ProjectDTO> getByProjectStatus(String status) {
	    List<Project> p = repo.findByStatus(status);
	    List<ProjectDTO> dto = new ArrayList<ProjectDTO>();
	    for (Project project : p) {
	    	dto.add(convertEntityToDto(project));
			
		}
	    return dto; 
	}

	
	
	
	

}
