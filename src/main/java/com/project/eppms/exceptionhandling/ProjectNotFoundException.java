package com.project.eppms.exceptionhandling;

public class ProjectNotFoundException extends RuntimeException{
	
	public ProjectNotFoundException(String message) {
		super(message);
	}

}
