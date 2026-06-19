package com.project.eppms.serviceTest; 

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import com.project.eppms.dto.DepartmentDTO;
import com.project.eppms.entity.Department;
import com.project.eppms.exceptionhandling.DeptNotFoundException;
import com.project.eppms.repository.DepartmentRepo;
import com.project.eppms.service.DepartmentService;

@ExtendWith(MockitoExtension.class)
public class DepartmentServiceTest {
	@InjectMocks
	DepartmentService service;
	
	@Mock
	DepartmentRepo repo;
	
	@Test
	public void createDeptTest() {
		
		DepartmentDTO dto= new DepartmentDTO();
		dto.setDeptId(1);
		dto.setDeptName("ISE");
		dto.setLocation("Delhi");
		dto.setBudget(65234652.76);
		
		Department entity = new Department();
		entity.setDeptId(1);
		entity.setDeptName("ISE");
		entity.setLocation("Delhi");
		entity.setBudget(65234652.76);
		
		Mockito.when(repo.save(Mockito.any(Department.class))).thenReturn(entity);
		
		DepartmentDTO resdto = service.createDept(dto);
	}
	
	@Test
	public void getAllDept() {

		Department dept = new Department();
		dept.setDeptId(1);
		dept.setDeptName("Sales");
		dept.setBudget(53658.86);
		dept.setLocation("JK");
		
		Department dept2 = new Department();
		dept2.setDeptId(2);
		dept2.setDeptName("Finance");
		dept2.setBudget(67564589.86);
		dept2.setLocation("Mumbai");
		
		List<Department> dep = Arrays.asList(dept,dept2);
		Mockito.when(repo.findAll()).thenReturn(dep);
		
		List<Department> result = service.getAllDept();
		assertEquals(2, result.size());
		
		verify(repo,times(1)).findAll();
	}
	
	@Test
	public void getByIdTest() {
		Department obj = new Department();
		obj.setDeptId(5);
		obj.setDeptName("IT");
		obj.setLocation("Bangalore");
		obj.setBudget(6436256.72);
		
		when(repo.findById(5)).thenReturn(Optional.of(obj));
		
		Optional<Department> result = service.getById(5);
		assertTrue(result.isPresent());
		assertEquals("IT",result.get().getDeptName());
		
		verify(repo, times(2)).findById(5);
		
	}
	
	@Test
	public void deptNotFoundTest() {
		when(repo.findById(1)).thenReturn(Optional.empty());
		
		try {
			service.getById(1);
			fail("Exception expected");
			
		} catch (DeptNotFoundException e) {
			assertEquals("Department not found", e.getMessage());
		}
	}
	
	@Test
	public void updateDeptTest() {
		
		Department exDept = new Department(1,"IT","Bangalore",87956544.76);
		
		DepartmentDTO dto = new DepartmentDTO();
		dto.setDeptName("HR");
		dto.setLocation("Mumbai");
		dto.setBudget(675647.87);
		
		when(repo.findById(1)).thenReturn(Optional.of(exDept));
		when(repo.save(any(Department.class))).thenReturn(exDept);
		
		DepartmentDTO result = service.updateDept(1, dto);
		
		assertNotNull(result);
		
		verify(repo, times(1)).findById(1);
		
		verify(repo, times(1)).save(any(Department.class));
	}
	
	@Test
	public void updateDeptNotFound() {
		when(repo.findById(1)).thenReturn(Optional.empty());
		
		DepartmentDTO dto = new DepartmentDTO();
		
		DepartmentDTO result = service.updateDept(1, dto);
		
		assertNull(result);
		
	}
	
	@Test
	public void deleteDeptTest() {
		Department dept = new Department(1, "IT" ,"Delhi",7375483.87);
		
		when(repo.findById(1)).thenReturn(Optional.of(dept));
		
		String result = service.deleteDept(1);
		
		assertEquals("deleted successfully", result);
		
		verify(repo,times(1)).deleteById(1);
	}
	
	@Test
	public void deleteDeptNotfound() {
		when(repo.findById(1)).thenReturn(Optional.empty());
		
		String result = service.deleteDept(1);
		assertEquals("id not found in the database", result);
	}
	

}
