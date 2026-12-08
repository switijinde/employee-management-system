package com.employee.employee_management.dto;


import jakarta.validation.constraints.Positive;

public class EmployeePatchDTO {

    private String department;

    @Positive(message = "Salary must be greater than zero")
    private Long salary;

    private String status;

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Long getSalary() {
        return salary;
    }

    public void setSalary(Long salary) {
        this.salary = salary;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}