package com.employee.employee_management.exception;

public class DepartmentHasEmployeesException extends RuntimeException {

    public DepartmentHasEmployeesException(String message) {
        super(message);
    }
}