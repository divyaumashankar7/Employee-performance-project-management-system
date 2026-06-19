package com.project.eppms.serviceTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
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

import com.project.eppms.dto.PerformanceReviewDTO;
import com.project.eppms.entity.Employee;
import com.project.eppms.entity.PerformanceReview;
import com.project.eppms.exceptionhandling.ReviewNotFoundException;
import com.project.eppms.repository.EmployeeRepo;
import com.project.eppms.repository.PerformanceReviewRepo;
import com.project.eppms.service.PerformanceReviewService;

@ExtendWith(MockitoExtension.class)
public class PerformanceReviewServiceTest {
	@Mock
    private PerformanceReviewRepo repo;

    @Mock
    private EmployeeRepo repo1;

    @InjectMocks
    private PerformanceReviewService service;

    @Test
    void testCreateReview() {

        Employee emp = new Employee();
        emp.setEmpId(1);

        PerformanceReviewDTO dto = new PerformanceReviewDTO();
        dto.setRatings(4.5);
        dto.setComments("Excellent");
        dto.setFeedback("Good");
        dto.setReviewDate(LocalDate.now());
        dto.setEmpId(1);

        PerformanceReview review = new PerformanceReview();
        review.setRatings(4.5);
        review.setComments("Excellent");
        review.setFeedback("Good");
        review.setReviewDate(LocalDate.now());

        when(repo1.findById(1)).thenReturn(Optional.of(emp));

        when(repo.save(any(PerformanceReview.class))).thenReturn(review);

        PerformanceReviewDTO result =service.createReview(dto);

        assertNotNull(result);
        assertEquals(4.5, result.getRatings());

        verify(repo).save(any(PerformanceReview.class));
    }
    @Test
    void testCreateReviewEmployeeNotFound() {

        PerformanceReviewDTO dto = new PerformanceReviewDTO();

        dto.setEmpId(999);
        dto.setRatings(4.5);
        dto.setComments("Good");
        dto.setFeedback("Keep going");

        when(repo1.findById(999)).thenReturn(Optional.empty());

        RuntimeException ex =assertThrows(RuntimeException.class,() -> service.createReview(dto));

        assertEquals("Employee Not Found", ex.getMessage());
    }

    @Test
    void testGetAllReview() {

        PerformanceReview r1 = new PerformanceReview();
        PerformanceReview r2 = new PerformanceReview();

        when(repo.findAll()) .thenReturn(Arrays.asList(r1, r2));

        assertEquals(2,service.getAllReview().size());

        verify(repo).findAll();
    }

    @Test
    void testGetReviewById() {

        PerformanceReview review =
                new PerformanceReview();

        review.setReviewId(1);

        when(repo.findById(1)).thenReturn(Optional.of(review));

        Optional<PerformanceReview> result =service.getReviewById(1);

        assertTrue(result.isPresent());
    }

    @Test
    void testGetReviewByIdNotFound() {

        when(repo.findById(1)).thenReturn(Optional.empty());

        assertThrows(ReviewNotFoundException.class,() -> service.getReviewById(1));
    }

    @Test
    void testUpdateReview() {

        Employee emp = new Employee();
        emp.setEmpId(1);

        PerformanceReview review =new PerformanceReview();

        review.setReviewId(1);

        PerformanceReviewDTO dto =new PerformanceReviewDTO();

        dto.setRatings(5.0);
        dto.setComments("Outstanding");
        dto.setFeedback("Promotion");
        dto.setReviewDate(LocalDate.now());
        dto.setEmpId(1);

        when(repo.findById(1)) .thenReturn(Optional.of(review));

        when(repo1.findById(1)) .thenReturn(Optional.of(emp));

        when(repo.save(any(PerformanceReview.class))) .thenReturn(review);

        PerformanceReviewDTO result = service.updateReview(1, dto);

        assertNotNull(result);

        verify(repo).save(any( PerformanceReview.class));
    }

    @Test
    void testUpdateReviewNotFound() {

        when(repo.findById(1)).thenReturn(Optional.empty());

        PerformanceReviewDTO dto =new PerformanceReviewDTO();

        assertThrows(RuntimeException.class,() -> service.updateReview(1, dto));
    }
    @Test
    void testUpdateReviewEmployeeNotFound() {

        PerformanceReview review =new PerformanceReview();

        review.setReviewId(1);

        PerformanceReviewDTO dto = new PerformanceReviewDTO();

        dto.setEmpId(999);

        when(repo.findById(1)) .thenReturn(Optional.of(review));

        when(repo1.findById(999)) .thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.updateReview(1, dto));

        assertEquals("Employee Not Found", ex.getMessage());
    }

    @Test
    void testDeleteReview() {

        PerformanceReview review = new PerformanceReview();

        review.setReviewId(1);

        when(repo.findById(1)).thenReturn(Optional.of(review));

        String result =service.deleteReview(1);

        assertEquals("deleted successfully", result);

        verify(repo).deleteById(1);
    }

    @Test
    void testDeleteReviewNotFound() {

        when(repo.findById(1)).thenReturn(Optional.empty());

        String result =service.deleteReview(1);

        assertEquals("Review not found ",result);
    }

    @Test
    void testGetReviewByRating() {

        PerformanceReview r1 =new PerformanceReview();

        PerformanceReview r2 =new PerformanceReview();

        when(repo.findByRatingsGreaterThan(4)).thenReturn(Arrays.asList(r1, r2));

        assertEquals( 2, service.getReviewByRating(4).size());

        verify(repo).findByRatingsGreaterThan(4);
    }

    @Test
    void testGetReviewBetweenDates() {

        LocalDate start = LocalDate.of(2025,1,1);

        LocalDate end =LocalDate.of(2025,12,31);

        PerformanceReview r1 =new PerformanceReview();

        when(repo.findByReviewDateBetween(start,end)).thenReturn(Arrays.asList(r1));

        assertEquals(1, service.getReviewBetweenDates(start,end).size());

        verify(repo) .findByReviewDateBetween( start,end);
    }

    @Test
    void testGetReviewBetweenDatesEmpty() {

        LocalDate start =LocalDate.of(2025,1,1);

        LocalDate end =LocalDate.of(2025,12,31);

        when(repo.findByReviewDateBetween(start,end)).thenReturn(Collections.emptyList());

        assertTrue(service.getReviewBetweenDates(start,end).isEmpty());
    } 

}
