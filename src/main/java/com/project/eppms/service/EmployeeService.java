package com.project.eppms.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.eppms.dto.EmployeeDTO;
import com.project.eppms.entity.Department;
import com.project.eppms.entity.Employee;
import com.project.eppms.entity.Project;
import com.project.eppms.exceptionhandling.EmpNotFoundException;
import com.project.eppms.exceptionhandling.ProjectNotFoundException;
import com.project.eppms.repository.DepartmentRepo;
import com.project.eppms.repository.EmployeeRepo;
import com.project.eppms.repository.ProjectRepo;

@Service
public class EmployeeService {
	@Autowired
	EmployeeRepo repo;
	
	@Autowired
	DepartmentRepo repo1;
	
	@Autowired
	ProjectRepo repo2;

	public EmployeeDTO createEmployee(EmployeeDTO eobj) {
		System.out.println("Calling repository");
		
		Employee emp = convertDtoToEntity(eobj);
		
		Employee empl = repo.save(emp);
		
		return convertEntityToDto(empl);
	}

	private EmployeeDTO convertEntityToDto(Employee empl) {
		// TODO Auto-generated method stub
		EmployeeDTO employee = new EmployeeDTO();
		employee.setEmpName(empl.getEmpName());
		employee.setEmail(empl.getEmail());
		employee.setDesignation(empl.getDesignation());
		employee.setMobileNo(empl.getMobileNo());
		employee.setSalary(empl.getSalary());
		employee.setJoiningDate(empl.getJoiningDate());
		
		if(empl.getDepartment() != null) {
			employee.setDept_id(empl.getDepartment().getDeptId());
		}
		return employee;
	}

	private Employee convertDtoToEntity(EmployeeDTO eobj) {
		// TODO Auto-generated method stub
		Employee emp1 = new Employee();
		emp1.setEmpName(eobj.getEmpName());
		emp1.setEmail(eobj.getEmail());
		emp1.setDesignation(eobj.getDesignation());
		emp1.setMobileNo(eobj.getMobileNo());
		emp1.setSalary(eobj.getSalary());
		emp1.setJoiningDate(eobj.getJoiningDate());
		
		 Department dept = repo1.findById(eobj.getDept_id())
		            .orElseThrow(() -> new RuntimeException("Department Not Found"));

		    emp1.setDepartment(dept);
		return emp1;
	}

	public List<Employee> getAllEmp() {
		return repo.findAll();
	}

	public Optional<Employee> getByEmpId(int id) {
		Optional<Employee> entity = repo.findById(id);
		if(entity.isEmpty()) {
			throw new EmpNotFoundException("Employee not found");
		}
		return repo.findById(id);
	}

	
	public EmployeeDTO updateEmp(int id, EmployeeDTO eobj) {
		Optional<Employee> opEmp = repo.findById(id);
		if(opEmp.isPresent()) {
			Employee emp = opEmp.get();
			emp.setEmpName(eobj.getEmpName());
			emp.setEmail(eobj.getEmail());
			emp.setDesignation(eobj.getDesignation());
			emp.setMobileNo(eobj.getMobileNo());
			emp.setSalary(eobj.getSalary());
			emp.setJoiningDate(eobj.getJoiningDate());
			
			Department dept = repo1.findById(eobj.getDept_id())
	                .orElseThrow(() -> new RuntimeException("Department with id" +eobj.getDept_id()+"not Found"));

	        emp.setDepartment(dept);

	        Employee updated = repo.save(emp);

	        return convertEntityToDto(updated);
	    }
		return null;
	}

	public String deleteEmp(int id) {
		System.out.println("delete by ID service layer called.......");
		Optional<Employee> emp = repo.findById(id);
		
		if(emp.isPresent()) {
			System.out.println(emp.get());
			repo.deleteById(id);
			return "deleted successfully";
		}else {
			return "id not found in the database";
		}
	}

	public String assignProject(int empId, int projId) {
		Employee employee = repo.findById(empId)
	            .orElseThrow(() ->
	                    new EmpNotFoundException("Employee Not Found"));

	    Project project = repo2.findById(projId)
	            .orElseThrow(() ->
	                    new ProjectNotFoundException("Project Not Found"));

	    employee.getProjects().add(project);

	    repo.save(employee);

	    return "Project Assigned Successfully";
		
		
	}

	public List<EmployeeDTO> getEmpName(String empName) {
		 List<Employee> employees = repo.findByEmpName(empName);
		 List<EmployeeDTO> dtoList = new ArrayList<EmployeeDTO>();

		 for(Employee emp : employees) {
			    dtoList.add(convertEntityToDto(emp));
			}

			return dtoList;
	}

	public List<EmployeeDTO> getEmpByDesignation(String designation) {
		List<Employee> d = repo.findByDesignation(designation);
		List<EmployeeDTO> dtoList1 = new ArrayList<EmployeeDTO>();
		
		for(Employee emp : d) {
			dtoList1.add(convertEntityToDto(emp));	
		}
		return dtoList1;
	}

	public List<EmployeeDTO> getEmpByEmpNameAndSalary(String empName, double salary) {
		List<Employee> ns = repo.findByEmpNameAndSalary(empName, salary);
		List<EmployeeDTO> dto = new ArrayList<EmployeeDTO>();
		
		for(Employee e :ns) {
			dto.add(convertEntityToDto(e));
		}
		
		
		return dto;
	}

	public List<EmployeeDTO> getSalary(double salary) {
		List<Employee> sal = repo.findBySalaryGreaterThan(salary);
		List<EmployeeDTO> dto = new ArrayList<EmployeeDTO>();
		
		for(Employee em : sal) {
			dto.add(convertEntityToDto(em));
		}
		return dto;
	}

	public List<EmployeeDTO> getSalaryBetween(double salary1, double salary2) {
		List<Employee> sal = repo.findBySalaryBetween(salary1, salary2);
		List<EmployeeDTO> dto = new ArrayList<EmployeeDTO>();
		
		for(Employee m : sal) {
			dto.add(convertEntityToDto(m));
		}
	
		return dto;
	}

	public List<Employee> getByDeptName(String deptName) {

		return repo.findByDepartmentDeptName(deptName);
	}
	
	

	
	
	

}
