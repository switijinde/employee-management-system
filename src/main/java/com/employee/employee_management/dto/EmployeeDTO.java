package com.employee.employee_management.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class EmployeeDTO {
	 @NotBlank(message= "Name is required")
	  private String name;
	 
	 @NotBlank(message= "Email is required")
	 @Email(message="Please enter a valid email")
	  private String email;
	 
	 @NotBlank(message= "Phone number is required")
	  private String phone_number;
	 
	 @NotBlank(message= "Department is required")
	  private String department;
	 
	 @NotBlank(message="Designation is required")
	  private String designation;
	 
	 @Positive(message= "Salary must be greater than zero")
	  private long salary;
	 
	 @NotNull(message = "Joining date is required")
	  private LocalDate joining_date;
	 
	 @NotBlank(message = "Status is required")
	  private String status;
	 
	 private Long departmentId;
	 
	  public String getName() {
		  return name;
	  }
	  public void setName(String name) {
		  this.name = name;
	  }
	  public String getEmail() {
		  return email;
	  }
	  public void setEmail(String email) {
		  this.email = email;
	  }
	  public String getPhone_number() {
		  return phone_number;
	  }
	  public void setPhone_number(String phone_number) {
		  this.phone_number = phone_number;
	  }
	  public String getDepartment() {
		  return department;
	  }
	  public void setDepartment(String department) {
		  this.department = department;
	  }
	  public String getDesignation() {
		  return designation;
	  }
	  public void setDesignation(String designation) {
		  this.designation = designation;
	  }
	  public long getSalary() {
		  return salary;
	  }
	  public void setSalary(long salary) {
		  this.salary = salary;
	  }
	  public LocalDate getJoining_date() {
		  return joining_date;
	  }
	  public void setJoining_date(LocalDate joining_date) {
		  this.joining_date = joining_date;
	  }
	  public String getStatus() {
		  return status;
	  }
	  public void setStatus(String status) {
		  this.status = status;
	  }
	  
	  public Long getDepartmentId() {
		    return departmentId;
		}

		public void setDepartmentId(Long departmentId) {
		    this.departmentId = departmentId;
		}
}
