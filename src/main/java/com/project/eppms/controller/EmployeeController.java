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

import com.project.eppms.dto.EmployeeDTO;
import com.project.eppms.entity.Employee;
import com.project.eppms.service.EmployeeService;

@RestController
public class EmployeeController {
	@Autowired
	EmployeeService service;
	
	@PostMapping("/createEmp")
	public EmployeeDTO createEmployee(@RequestBody EmployeeDTO eobj) {
		System.out.println(eobj);
		return service.createEmployee(eobj);
	}
	
	@GetMapping("/getAllEmployee")
	public List<Employee> getAllEmp(){
		return service.getAllEmp();
	}
	
	@GetMapping("/getByEmpId")
	public Optional<Employee> getByEmpId(@RequestParam int id){
		return service.getByEmpId(id); 
	}
	
	@PutMapping("/updateEmp/{id}")
	public EmployeeDTO updateEmp(@PathVariable int id,@RequestBody EmployeeDTO eobj){
		return service.updateEmp(id, eobj);
	}
	
	@DeleteMapping("/deleteEmp")
	public String deleteEmp(@RequestParam int id) {
		System.out.println("delete API calling........");
		System.out.println("The requested id is: "+ id);
		return service.deleteEmp(id);
	}
	
	@PostMapping("/assignProject/{empId}/{projId}")
	public String assignProject(@PathVariable int empId,@PathVariable int projId) {
		return service.assignProject(empId,projId);
	}
	
	@GetMapping("/getEmpName/{empName}")
	public List<EmployeeDTO> getEmpName(@PathVariable String empName) {
		return service.getEmpName(empName);
		
	}
	
	@GetMapping("/getEmpByDesignation/{designation}")
	public List<EmployeeDTO> getEmpByDesignation(@PathVariable String designation){
		return service.getEmpByDesignation(designation);
	}
	
	@GetMapping("/getEmpByEmpNameAndSalary/{empName}/{salary}")
	public List<EmployeeDTO> getEmpByEmpNameAndSalary(@PathVariable String empName,@PathVariable double salary){
		return service.getEmpByEmpNameAndSalary(empName,salary);
	}
			
	@GetMapping("getSalary/{salary}")
	public List<EmployeeDTO> getSalary(@PathVariable double salary){
		return service.getSalary(salary);
	}
	
	@GetMapping("/getSalaryBetween/{salary1}/{salary2}")
		public List<EmployeeDTO> getSalaryBetween(@PathVariable double salary1, @PathVariable double salary2){
			return service.getSalaryBetween(salary1,salary2);
		}
	
	@GetMapping("/getByDeptName")
	public List<Employee> getByDeptName(@RequestParam String deptName){
		return service.getByDeptName(deptName);
	}
	
	
	
 
}
