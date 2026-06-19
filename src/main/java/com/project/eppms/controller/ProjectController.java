package com.project.eppms.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.project.eppms.dto.ProjectDTO;
import com.project.eppms.entity.Project;
import com.project.eppms.service.ProjectService;

@RestController
public class ProjectController {
	
	@Autowired
	ProjectService service;
	
	@PostMapping("/createProject")
	public ProjectDTO createProject(@RequestBody ProjectDTO proj) {
		return service.createProject(proj);
	}
	
	@GetMapping("/getAllProject")
	public List<Project> getAllProject(){
		return service.getAllProject();
	}
	
	@GetMapping("/getProjectById")
	public Optional<Project> getProjectById(@RequestParam int id){
		return service.getProjectById(id);
	}
	
	@PutMapping("/updateProject/{id}")
	public ProjectDTO updateProject(@RequestBody ProjectDTO pro, @PathVariable int id) {
		return service.updateProject(id, pro);
	}
	
	@DeleteMapping("/deleteProject")
	public String deleteProject(@RequestParam int id){
		System.out.println("delete API calling........");
		System.out.println("The requested id is: "+ id);
		return service.deleteProject(id);
	}
	@GetMapping("/getByProjectStatus")
	public List<ProjectDTO> getByProjectStatus(@RequestParam String status){
		return service.getByProjectStatus(status);  
	}
	

}
