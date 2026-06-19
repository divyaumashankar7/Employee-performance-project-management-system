package com.project.eppms.exceptionhandling;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	public ResponseEntity<String> handleDeptNotFound(DeptNotFoundException ex){
		return new ResponseEntity<String>(ex.getMessage(),HttpStatus.BAD_REQUEST);
	}
	
	public ResponseEntity<String> handleEmpNotFound(EmpNotFoundException emp){
		return new ResponseEntity<String>(emp.getMessage(),HttpStatus.BAD_REQUEST);
	}
	
	public ResponseEntity<String> handleReviewNotfound(ReviewNotFoundException re) {
		return new ResponseEntity<String>(re.getMessage(),HttpStatus.BAD_REQUEST);
		
	}
	
	public ResponseEntity<String> handleProjectNotFound(ProjectNotFoundException pro){
		return new ResponseEntity<String> (pro.getMessage(),HttpStatus.BAD_REQUEST);
	}

}
