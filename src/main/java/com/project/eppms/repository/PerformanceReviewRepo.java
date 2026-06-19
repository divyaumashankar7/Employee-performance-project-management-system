package com.project.eppms.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.eppms.entity.PerformanceReview;

public interface PerformanceReviewRepo extends JpaRepository<PerformanceReview, Integer>{
	List<PerformanceReview> findByRatingsGreaterThan(double ratings);
	
	 List<PerformanceReview> findByReviewDateBetween(LocalDate startDate,LocalDate endDate);


}
