package com.project.eppms.controller;

import java.time.LocalDate;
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

import com.project.eppms.dto.PerformanceReviewDTO;
import com.project.eppms.entity.PerformanceReview;
import com.project.eppms.service.PerformanceReviewService;

@RestController
public class PerformanceReviewController {
	
	@Autowired
	PerformanceReviewService service;
	
	@PostMapping("/createReview")
	public PerformanceReviewDTO createReview(@RequestBody PerformanceReviewDTO pobj) {
		System.out.println(pobj);
		return service.createReview(pobj);
	}
	
	@GetMapping("/getAllReview")
	public List<PerformanceReview> getAllReview() {
		return service.getAllReview();
	}
	
	@GetMapping("/getReviewById")
	public Optional<PerformanceReview> getReviewById(@RequestParam int id) {
		return service.getReviewById(id);
	}
	
	@PutMapping("/updateReview/{id}")
	public PerformanceReviewDTO updateReview(@PathVariable int id, @RequestBody PerformanceReviewDTO pobj){
		return service.updateReview(id,pobj);
	}
	
	@DeleteMapping("/deleteReview")
	public String deleteReview(@RequestParam int id) {
		System.out.println("delete API calling........");
		System.out.println("The requested id is: "+ id);
		return service.deleteReview(id);
	}
	
	@GetMapping("/reviewByRating")
	public List<PerformanceReview> getReviewByRating(@RequestParam double rating){

	    return service.getReviewByRating(rating);
	}
	
	@GetMapping("/reviewBetweenDates")
	public List<PerformanceReview>
	getReviewBetweenDates( @RequestParam LocalDate startDate,@RequestParam LocalDate endDate){

	    return service.getReviewBetweenDates(startDate, endDate);
	}

}
