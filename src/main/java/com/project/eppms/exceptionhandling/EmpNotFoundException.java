package com.project.eppms.exceptionhandling;

public class EmpNotFoundException extends RuntimeException{
	public EmpNotFoundException(String message) {
		super(message);
	}

}
