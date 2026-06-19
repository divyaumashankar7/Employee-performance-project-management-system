package com.project.eppms.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class PerformanceReview {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int reviewId;
	private double ratings;
	private String comments;
	private LocalDate reviewDate;
	private String feedback;
	
	@ManyToOne
	@JoinColumn(name= "empId")
	private Employee employee;
	
	
	public PerformanceReview() {
	
	}
	
	public PerformanceReview(int reviewId, double ratings, String comments, LocalDate reviewDate, String feedback) {
		
		this.reviewId = reviewId;
		this.ratings = ratings;
		this.comments = comments;
		this.reviewDate = reviewDate;
		this.feedback = feedback;
	}


	public int getReviewId() {
		return reviewId;
	}


	public void setReviewId(int reviewId) {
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
	
	

	public Employee getEmployee() {
	    return employee;
	}

	public void setEmployee(Employee employee) {
	    this.employee = employee;
	}


	@Override
	public String toString() {
		return "PerformanceReview [reviewId=" + reviewId + ", ratings=" + ratings + ", comments=" + comments
				+ ", reviewDate=" + reviewDate + ", feedback=" + feedback + "]";
	}
	
	

}
