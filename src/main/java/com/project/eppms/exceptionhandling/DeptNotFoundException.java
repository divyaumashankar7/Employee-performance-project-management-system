package com.project.eppms.exceptionhandling;

public class DeptNotFoundException extends RuntimeException{
	public DeptNotFoundException(String message) {
		super(message);
	}
	

}
