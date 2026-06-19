package com.project.eppms.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.project.eppms.dto.PerformanceReviewDTO;
import com.project.eppms.entity.Employee;
import com.project.eppms.entity.PerformanceReview;
import com.project.eppms.exceptionhandling.ReviewNotFoundException;
import com.project.eppms.repository.EmployeeRepo;
import com.project.eppms.repository.PerformanceReviewRepo;

@Service
public class PerformanceReviewService {
	
	@Autowired
	PerformanceReviewRepo repo;
	
	@Autowired
	EmployeeRepo repo1;

	public PerformanceReviewDTO createReview(PerformanceReviewDTO pobj) {
		System.out.println("calling repository");
		PerformanceReview perf = convertDtoToEntity(pobj);
		
		PerformanceReview perf2 = repo.save(perf);
		return convertEntityToDto(perf2);
	} 

	private PerformanceReviewDTO convertEntityToDto(PerformanceReview perf2) {
		PerformanceReviewDTO p = new PerformanceReviewDTO();
		p.setReviewDate(perf2.getReviewDate());
		p.setRatings(perf2.getRatings());
		p.setComments(perf2.getComments());
		p.setFeedback(perf2.getFeedback());
		return p;
	}

	private PerformanceReview convertDtoToEntity(PerformanceReviewDTO pobj) {
		PerformanceReview per = new PerformanceReview();
		per.setReviewDate(pobj.getReviewDate());
		per.setRatings(pobj.getRatings());
		per.setFeedback(pobj.getFeedback());
		per.setComments(pobj.getComments());
		
		Employee emp = repo1.findById(pobj.getEmpId())
		        .orElseThrow(() -> new RuntimeException("Employee Not Found"));

		per.setEmployee(emp);
		return per;
	}

	public List<PerformanceReview> getAllReview() {
		
		return repo.findAll();
	}

	public Optional<PerformanceReview> getReviewById(int id) {
		Optional<PerformanceReview> entity = repo.findById(id);
		if(entity.isEmpty()){
			throw new ReviewNotFoundException("Performance Review not found");
		}
		
		return repo.findById(id);
	}

	public PerformanceReviewDTO updateReview(int id, PerformanceReviewDTO pobj) {

	    Optional<PerformanceReview> opemp = repo.findById(id);

	    if(opemp.isPresent()) {

	        PerformanceReview per = opemp.get();

	        per.setRatings(pobj.getRatings());
	        per.setReviewDate(pobj.getReviewDate());
	        per.setComments(pobj.getComments());
	        per.setFeedback(pobj.getFeedback());

	        Employee emp = repo1.findById(pobj.getEmpId())
	                .orElseThrow(() -> new RuntimeException("Employee Not Found"));

	        per.setEmployee(emp);

	        PerformanceReview updated = repo.save(per);

	        return convertEntityToDto(updated);
	    }

	    throw new RuntimeException("Review Not Found");
	}

	public String deleteReview(int id) {
		System.out.println("delete by ID service layer called.......");
		Optional<PerformanceReview> per = repo.findById(id);
		if(per.isPresent()) {
			System.out.println(per.get());
			repo.deleteById(id);
			return "deleted successfully";
		}else { 
			return "Review not found ";
		}
	}

	public List<PerformanceReview> getReviewByRating(double rating) {
		
		return repo.findByRatingsGreaterThan(rating);
	}

	public List<PerformanceReview> getReviewBetweenDates(LocalDate startDate, LocalDate endDate) {
		
		 return repo.findByReviewDateBetween(startDate,endDate);
	}

}
