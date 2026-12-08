package com.employee.employee_management.exception;

public class EmployeeNotFoundException extends RuntimeException {
	 public EmployeeNotFoundException(String message) {
	        super(message);  //Parent exception ला error message पाठवतो.
	    }
}
