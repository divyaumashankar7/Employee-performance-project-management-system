package com.project.eppms.exceptionhandling;

public class ReviewNotFoundException extends RuntimeException{
	public ReviewNotFoundException (String message) {
		super(message);
	}

}
