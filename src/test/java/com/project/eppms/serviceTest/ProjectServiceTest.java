package com.project.eppms.serviceTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.project.eppms.dto.ProjectDTO;
import com.project.eppms.entity.Project;
import com.project.eppms.exceptionhandling.ProjectNotFoundException;
import com.project.eppms.repository.EmployeeRepo;
import com.project.eppms.repository.ProjectRepo;
import com.project.eppms.service.ProjectService;

@ExtendWith(MockitoExtension.class)
public class ProjectServiceTest {
	@InjectMocks
	ProjectService service;
	
	@Mock
	ProjectRepo repo;
	
	 @Mock
	    private EmployeeRepo repo2;


	    @Test
	    void testCreateProject() {

	        ProjectDTO dto = new ProjectDTO();
	        dto.setProjectName("EMS");
	        dto.setClientName("Infosys");
	        dto.setStartDate(LocalDate.now());
	        dto.setEndDate(LocalDate.now().plusMonths(6));
	        dto.setStatus("ONGOING");

	        Project savedProject = new Project();
	        savedProject.setProjectId(1);
	        savedProject.setProjectName("EMS");
	        savedProject.setClientName("Infosys");
	        savedProject.setStartDate(dto.getStartDate());
	        savedProject.setEndDate(dto.getEndDate());
	        savedProject.setStatus("ONGOING");

	        when(repo.save(any(Project.class))).thenReturn(savedProject);

	        ProjectDTO result = service.createProject(dto);

	        assertNotNull(result);
	        assertEquals("EMS", result.getProjectName());

	        verify(repo, times(1)).save(any(Project.class));
	    }

	    @Test
	    void testGetAllProject() {

	        Project p1 = new Project();
	        p1.setProjectId(1);

	        Project p2 = new Project();
	        p2.setProjectId(2);

	        when(repo.findAll()).thenReturn(Arrays.asList(p1, p2));

	        assertEquals(2, service.getAllProject().size());

	        verify(repo, times(1)).findAll();
	    }

	    @Test
	    void testGetProjectById() {

	        Project project = new Project();
	        project.setProjectId(1);

	        when(repo.findById(1)).thenReturn(Optional.of(project));

	        Optional<Project> result =service.getProjectById(1);

	        assertTrue(result.isPresent());

	        verify(repo, times(2)).findById(1);
	    }

	    @Test
	    void testGetProjectByIdNotFound() {

	        when(repo.findById(1)).thenReturn(Optional.empty());

	        assertThrows(ProjectNotFoundException.class,() -> service.getProjectById(1));
	    }

	    @Test
	    void testUpdateProject() {

	        Project existing = new Project();
	        existing.setProjectId(1);
	        existing.setProjectName("Old Project");

	        ProjectDTO dto = new ProjectDTO();
	        dto.setProjectName("New Project");
	        dto.setClientName("Amazon");
	        dto.setStartDate(LocalDate.now());
	        dto.setEndDate(LocalDate.now().plusMonths(3));
	        dto.setStatus("ONGOING");

	        when(repo.findById(1)).thenReturn(Optional.of(existing));

	        when(repo.save(any(Project.class))).thenReturn(existing);

	        ProjectDTO result =  service.updateProject(1, dto);

	        assertNotNull(result);

	        verify(repo).findById(1);
	        verify(repo).save(any(Project.class));
	    }

	    @Test
	    void testUpdateProjectNotFound() {

	        when(repo.findById(1)).thenReturn(Optional.empty());

	        ProjectDTO dto = new ProjectDTO();

	        ProjectDTO result =service.updateProject(1, dto);

	        assertNull(result);
	    }

	    @Test
	    void testDeleteProject() {

	        Project project = new Project();
	        project.setProjectId(1);

	        when(repo.findById(1)).thenReturn(Optional.of(project));

	        String result =service.deleteProject(1);

	        assertEquals("deleted successfully",result);

	        verify(repo).deleteById(1);
	    }

	    @Test
	    void testDeleteProjectNotFound() {

	        when(repo.findById(1)).thenReturn(Optional.empty());

	        String result =service.deleteProject(1);

	        assertEquals("id not found in database",result);
	    }

	    @Test
	    void testGetByProjectStatus() {

	        Project p1 = new Project();
	        p1.setProjectName("EMS");
	        p1.setStatus("ONGOING");

	        Project p2 = new Project();
	        p2.setProjectName("Banking Portal");
	        p2.setStatus("ONGOING");

	        when(repo.findByStatus("ONGOING")) .thenReturn(Arrays.asList(p1, p2));

	        assertEquals(2,service.getByProjectStatus("ONGOING").size());

	        verify(repo).findByStatus("ONGOING");
	    }

	    @Test
	    void testGetByProjectStatusEmpty() {

	        when(repo.findByStatus("COMPLETED")).thenReturn(Collections.emptyList());

	        assertTrue(service.getByProjectStatus("COMPLETED").isEmpty());
	    }
	 
	

}
