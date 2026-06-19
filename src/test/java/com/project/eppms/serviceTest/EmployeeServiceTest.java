package com.project.eppms.serviceTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import com.project.eppms.dto.EmployeeDTO;
import com.project.eppms.entity.Department;
import com.project.eppms.entity.Employee;
import com.project.eppms.entity.Project;
import com.project.eppms.exceptionhandling.EmpNotFoundException;
import com.project.eppms.exceptionhandling.ProjectNotFoundException;
import com.project.eppms.repository.DepartmentRepo;
import com.project.eppms.repository.EmployeeRepo;
import com.project.eppms.repository.ProjectRepo;
import com.project.eppms.service.EmployeeService;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {
	@InjectMocks
	EmployeeService service;
	
	@Mock
	EmployeeRepo repo;
	
	@Mock
	DepartmentRepo repo1;
	
	@Mock
	ProjectRepo repo2;
	
	@Test
	public void createEmpTest() {
		EmployeeDTO dto = new EmployeeDTO();
		dto.setEmpId(1);
		dto.setEmpName("Anu");
		dto.setEmail("anu@gmail.com");
		dto.setMobileNo("9876543212");
		dto.setDesignation("Cloud developer");
		dto.setJoiningDate(LocalDate.of(2022, 03, 14));
		dto.setSalary(76358.65);
		
		Employee e = new Employee();
		e.setEmpId(1);
		e.setEmpName("Anu");
		e.setEmail("anu@gmail.com");
		e.setMobileNo("9876543212");
		e.setDesignation("Cloud developer");
		e.setJoiningDate(LocalDate.of(2022, 03, 14));
		e.setSalary(76358.65);
		
		
		Department dept = new Department();
		dept.setDeptId(1);
		dept.setDeptName("IT");
		dept.setLocation("Delhi");
	    dept.setBudget(50000);

	    dto.setDept_id(1);
	    e.setDepartment(dept);
		

		when(repo1.findById(1)).thenReturn(Optional.of(dept));
		
		when(repo.save(Mockito.any(Employee.class))).thenReturn(e);
		
		EmployeeDTO result = service.createEmployee(dto);
		
		assertNotNull(result);
		assertEquals("Anu", result.getEmpName());
	}
	
	@Test
	public void createEmployeeDepartmentNotFoundTest() {

	    EmployeeDTO dto = new EmployeeDTO();

	    dto.setEmpName("Anu");
	    dto.setDept_id(1);

	    when(repo1.findById(1))
	            .thenReturn(Optional.empty());

	    assertThrows(RuntimeException.class,
	            () -> service.createEmployee(dto));
	}
	@Test
	public void getAllEmpTest() {
		
		Employee emp = new Employee();
		emp.setEmpId(1);
		emp.setEmpName("Anu");
		emp.setEmail("anu@gmail.com");
		emp.setMobileNo("9876543212");
		emp.setDesignation("Cloud developer");
		emp.setJoiningDate(LocalDate.of(2022, 03, 14));
		emp.setSalary(76358.65);
		
		Employee em = new Employee();
		em.setEmpId(2);
		em.setEmpName("Sam");
		em.setEmail("sam@gmail.com");
		em.setMobileNo("6765843242");
		em.setDesignation("Java developer");
		em.setJoiningDate(LocalDate.of(2020, 11, 28));
		em.setSalary(85672.87);
		
		List<Employee> list = Arrays.asList(emp,em);
		Mockito.when(repo.findAll()).thenReturn(list);
		
		List<Employee> result = service.getAllEmp();
		assertEquals(2, result.size());
		
		verify(repo, times(1)).findAll();
	}
	
	@Test
	public void getEmpByIdTest() {
		Employee emp = new Employee();
		emp.setEmpId(3);
		emp.setEmpName("Anu");
		emp.setEmail("anu@gmail.com");
		emp.setMobileNo("9876543212");
		emp.setDesignation("Cloud developer");
		emp.setJoiningDate(LocalDate.of(2022, 03, 14));
		emp.setSalary(76358.65);
		
		when(repo.findById(3)).thenReturn(Optional.of(emp));
		
		Optional<Employee> result = service.getByEmpId(3);
		assertTrue(result.isPresent());
		assertEquals("Anu", result.get().getEmpName());
		
		verify(repo, times(2)).findById(3);
		
	}
	
	@Test
	public void empNotFoundTest() {
		when(repo.findById(3)).thenReturn(Optional.empty());
		
		try {
			service.getByEmpId(3);
			fail("exception expected");
		} catch (EmpNotFoundException e) {
			assertEquals("Employee not found", e.getMessage());
		}
	}
	
	@Test
	public void updateEmpTest() {
		Employee exEmp = new Employee();
		exEmp.setEmpId(3);
		exEmp.setEmpName("Anu");
		exEmp.setEmail("anu@gmail.com");
		exEmp.setMobileNo("9876543212");
		exEmp.setDesignation("Cloud developer");
		exEmp.setJoiningDate(LocalDate.of(2022, 03, 14));
		exEmp.setSalary(76358.65);
		
		EmployeeDTO em = new EmployeeDTO();
		em.setEmpId(3);
		em.setEmpName("Sam");
		em.setEmail("sam@gmail.com");
		em.setMobileNo("6352689872");
		em.setDesignation("IT developer");
		em.setJoiningDate(LocalDate.of(2021, 06, 23));
		em.setSalary(88534.87);
		
		when(repo.findById(3)).thenReturn(Optional.of(exEmp));
        when(repo.save(any(Employee.class))).thenReturn(exEmp);
        Department dept = new Department();
        dept.setDeptId(1);
        dept.setDeptName("IT");
        dept.setLocation("Delhi");
        dept.setBudget(50000);

        em.setDept_id(1);
        exEmp.setDepartment(dept);

        when(repo1.findById(1)).thenReturn(Optional.of(dept));
		EmployeeDTO result = service.updateEmp(3, em);
		
		assertNotNull(result);
		assertEquals("Sam", result.getEmpName());
		assertEquals("sam@gmail.com", result.getEmail());
		
		verify(repo, times(1)).findById(3);
		
		verify(repo, times(1)).save(any(Employee.class));
		
	}
	
	@Test
	public void updateEmpNotFoundtest() {
		when(repo.findById(3)).thenReturn(Optional.empty());
		EmployeeDTO dto =new EmployeeDTO();
		EmployeeDTO result = service.updateEmp(3, dto);
		assertNull(result);
	}
	@Test
	public void updateEmpDepartmentNotFoundTest() {

	    Employee emp = new Employee();
	    emp.setEmpId(1);

	    EmployeeDTO dto = new EmployeeDTO();
	    dto.setDept_id(1);

	    when(repo.findById(1))
	            .thenReturn(Optional.of(emp));

	    when(repo1.findById(1))
	            .thenReturn(Optional.empty());

	    assertThrows(RuntimeException.class,
	            () -> service.updateEmp(1, dto));
	}
	
	@Test
	public void deleteEmpById() {
		Employee emp = new Employee();
		emp.setEmpId(3);
		emp.setEmpName("Anu");
		emp.setEmail("anu@gmail.com");
		emp.setMobileNo("9876543212");
		emp.setDesignation("Cloud developer");
		emp.setJoiningDate(LocalDate.of(2022, 03, 14));
		emp.setSalary(76358.65);
		
		when(repo.findById(3)).thenReturn(Optional.of(emp));
        String result = service.deleteEmp(3);
		
		assertEquals("deleted successfully", result);
		
		verify(repo,times(1)).deleteById(3);
	}
	
	@Test
	public void deleteEmpNotFound() {
		when(repo.findById(3)).thenReturn(Optional.empty());
		String result = service.deleteEmp(3);
		assertEquals("id not found in the database", result);
		
	}
	
	@Test
	public void assignProjectTests() {
		Employee emp= new Employee();
		emp.setEmpId(1);
		emp.setProjects(new ArrayList<>());
		
		Project pro = new Project();
		pro.setProjectId(10);
		
		when(repo.findById(1)).thenReturn(Optional.of(emp));
		when(repo2.findById(10)).thenReturn(Optional.of(pro));
		
		String result = service.assignProject(1, 10);
		
		assertEquals("Project Assigned Successfully", result);
		
		verify(repo,times(1)).findById(1);
		verify(repo2,times(1)).findById(10);
		verify(repo,times(1)).save(emp);
	}
	
	@Test
	public void assignProjectEmpNotFoundTest() {

	    when(repo.findById(1)).thenReturn(Optional.empty());

	    assertThrows( EmpNotFoundException.class,() -> service.assignProject(1, 10));

	    verify(repo, times(1)).findById(1);
	}
	
	@Test
	public void assignProjectProjectNotFoundTest() {

	    Employee emp = new Employee();
	    emp.setEmpId(1);

	    when(repo.findById(1)).thenReturn(Optional.of(emp));
	    when(repo2.findById(10)).thenReturn(Optional.empty());

	    assertThrows(ProjectNotFoundException.class,() -> service.assignProject(1, 10));

	    verify(repo, times(1)).findById(1);
	    verify(repo2, times(1)).findById(10);
	}
	
	@Test
	public void getEmpNameTest() {

	    Employee emp = new Employee();
	    emp.setEmpName("Anu");

	    Department dept = new Department();
	    dept.setDeptId(1);

	    emp.setDepartment(dept);

	    when(repo.findByEmpName("Anu")).thenReturn(List.of(emp));

	    List<EmployeeDTO> result =service.getEmpName("Anu");

	    assertEquals(1, result.size());

	    verify(repo, times(1)) .findByEmpName("Anu");
	}
	
	@Test
	public void getEmpByDesignationTest() {

	    Employee emp = new Employee();
	    emp.setDesignation("Developer");

	    Department dept = new Department();
	    dept.setDeptId(1);

	    emp.setDepartment(dept);

	    when(repo.findByDesignation("Developer")) .thenReturn(List.of(emp));

	    List<EmployeeDTO> result =service.getEmpByDesignation("Developer");

	    assertEquals(1, result.size());

	    verify(repo, times(1))
	            .findByDesignation("Developer");
	}

	@Test
	public void getEmpByEmpNameAndSalaryTest() {

	    Employee emp = new Employee();
	    emp.setEmpName("Anu");
	    emp.setSalary(50000);

	    Department dept = new Department();
	    dept.setDeptId(1);

	    emp.setDepartment(dept);

	    when(repo.findByEmpNameAndSalary("Anu", 50000.0)).thenReturn(List.of(emp));

	    List<EmployeeDTO> result =service.getEmpByEmpNameAndSalary("Anu", 50000);

	    assertEquals(1, result.size());

	    verify(repo, times(1)).findByEmpNameAndSalary("Anu", 50000.0);
	}
	
	@Test
	public void getSalaryTest() {

	    Employee emp = new Employee();
	    emp.setSalary(60000);

	    Department dept = new Department();
	    dept.setDeptId(1);

	    emp.setDepartment(dept);

	    when(repo.findBySalaryGreaterThan(50000)) .thenReturn(List.of(emp));

	    List<EmployeeDTO> result =service.getSalary(50000);

	    assertEquals(1, result.size());

	    verify(repo, times(1)).findBySalaryGreaterThan(50000);
	}
	
	@Test
	public void getSalaryBetweenTest() {

	    Employee emp = new Employee();
	    emp.setSalary(60000);

	    Department dept = new Department();
	    dept.setDeptId(1);

	    emp.setDepartment(dept);

	    when(repo.findBySalaryBetween( 50000, 70000)).thenReturn(List.of(emp));

	    List<EmployeeDTO> result =service.getSalaryBetween(
	                    50000, 70000);

	    assertEquals(1, result.size());

	    verify(repo, times(1)).findBySalaryBetween(
	                    50000, 70000);
	}
	
	@Test
	public void getByDeptNameTest() {

	    Employee emp = new Employee();

	    when(repo.findByDepartmentDeptName("IT")).thenReturn(List.of(emp));

	    List<Employee> result = service.getByDeptName("IT");

	    assertEquals(1, result.size());

	    verify(repo, times(1)).findByDepartmentDeptName("IT");
	}
	
	
	
}
