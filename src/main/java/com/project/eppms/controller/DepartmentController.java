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
import com.project.eppms.dto.DepartmentDTO;
import com.project.eppms.entity.Department;
import com.project.eppms.service.DepartmentService;

import jakarta.validation.Valid;

@RestController
public class DepartmentController {
	
	@Autowired
	DepartmentService service;
	
	@PostMapping("/createDept")
	public DepartmentDTO createDept(@Valid @RequestBody DepartmentDTO dobj) {
		System.out.println(dobj);
		return service.createDept(dobj);	
	}
	
	@GetMapping("/getAllDept")
	public List<Department> getAllDept(){
		return service.getAllDept();
	}
	
	@GetMapping("/getById")
	public Optional<Department> getById(@RequestParam int id){
		return service.getById(id);
	}
	  
	@PutMapping("/updateDept/{id}")
	public DepartmentDTO updateDept(@PathVariable int id, @RequestBody DepartmentDTO obj) {
		return service.updateDept(id,obj);
	}
	
	@DeleteMapping("/deleteDept")
	public String deleteDept(@RequestParam int id) {
		System.out.println("delete API calling........");
		System.out.println("The requested id is: "+ id);
		return service.deleteDept(id);
	}
}
