package com.project.eppms.dto;

import java.time.LocalDate;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;


public class PerformanceReviewDTO {
	private Integer reviewId;
	@Min(1)
	@Max(5)
	private double ratings;
	private String comments;
	private LocalDate reviewDate;
	private String feedback;
	private Integer empId;
	
	
	
	public PerformanceReviewDTO() {
	
	}
	
	public PerformanceReviewDTO(Integer reviewId, double ratings, String comments, LocalDate reviewDate, String feedback) {
		
		this.reviewId = reviewId;
		this.ratings = ratings;
		this.comments = comments;
		this.reviewDate = reviewDate;
		this.feedback = feedback;
	}


	public Integer getReviewId() {
		return reviewId;
	}


	public void setReviewId(Integer reviewId) {
		this.reviewId = reviewId;
	}


	public double getRatings() {
		return ratings;
	}


	public void setRatings(double ratings) {
		this.ratings = ratings;
	}


	public String getComments() {
		return comments;
	}


	public void setComments(String comments) {
		this.comments = comments;
	}


	public LocalDate getReviewDate() {
		return reviewDate;
	}


	public void setReviewDate(LocalDate reviewDate) {
		this.reviewDate = reviewDate;
	}


	public String getFeedback() {
		return feedback;
	}


	public void setFeedback(String feedback) {
		this.feedback = feedback;
	}
	public Integer getEmpId() {
		return empId;
	}
	
	public void setEmpId(Integer empId) {
		this.empId = empId;
	}
	
	@Override
	public String toString() {
		return "PerformanceReview [reviewId=" + reviewId + ", ratings=" + ratings + ", comments=" + comments
				+ ", reviewDate=" + reviewDate + ", feedback=" + feedback + "]";
	}

}
