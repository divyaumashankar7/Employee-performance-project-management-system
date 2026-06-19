package com.project.eppms.service;


import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.project.eppms.dto.DepartmentDTO;
import com.project.eppms.entity.Department;
import com.project.eppms.exceptionhandling.DeptNotFoundException;
import com.project.eppms.repository.DepartmentRepo;
@Service
public class DepartmentService {
	@Autowired
	DepartmentRepo repo;

	public DepartmentDTO createDept(DepartmentDTO dobj) {
		
		System.out.println("Calling repository");
		
		
        Department dept1 = convertDtoToEntity(dobj);
         Department dept2 =repo.save(dept1);
		return convertEntityToDto(dept2);
	}

	private DepartmentDTO convertEntityToDto(Department dept2) {
		
		DepartmentDTO dto = new DepartmentDTO();
//		dto.setDeptId(dept2.getDeptId());
		dto.setDeptName(dept2.getDeptName());
		dto.setLocation(dept2.getLocation());
		dto.setBudget(dept2.getBudget());
		
		return dto;
	}

	private Department convertDtoToEntity(DepartmentDTO dobj) {
		
		Department dept = new Department();
//		dept.setDeptId(dobj.getDeptId());
		dept.setDeptName(dobj.getDeptName());
		dept.setLocation(dobj.getLocation());
		dept.setBudget(dobj.getBudget());
		
		return dept;
	}

	public List<Department> getAllDept() {
		
		return repo.findAll();
	}

	public Optional<Department> getById(int id) {
		Optional<Department>  entity= repo.findById(id);
		
		if(entity.isEmpty()) {
			throw new DeptNotFoundException("Department not found");
		}
		return repo.findById(id);
	}

	public DepartmentDTO updateDept(int id, DepartmentDTO obj) {
		// TODO Auto-generated method stub
		Optional<Department> optionalDept = repo.findById(id);
		
		if(optionalDept.isPresent()) {
			
		Department dept = optionalDept.get();
		dept.setDeptName(obj.getDeptName());
		dept.setLocation(obj.getLocation());
		dept.setBudget(obj.getBudget());
		Department updated = repo.save(dept);
		
		return convertEntityToDto(updated);
		}else {
			return null;
		}
	}

	public String deleteDept(int id) {
		System.out.println("delete by ID service layer called.......");
		Optional<Department> obj = repo.findById(id);
		
		if(obj.isPresent()) {
			System.out.println(obj.get());
			repo.deleteById(id);
			return "deleted successfully";
		}else {
			return "id not found in the database";
		}
	}

}
