package com.employee.employee_management.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDate;

@Entity
public class Employee {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long emp_id;
  private String name;
  private String email;
  private String phone_number;
  private String department;
  @ManyToOne
  @JoinColumn(name = "department_id")
  private Department departmentDetails;
  private String designation;
  private long salary;
  private LocalDate joining_date;
  private String status;
  public Long getEmp_id() {
	return emp_id;
  }
  public void setEmp_id(Long emp_id) {
	this.emp_id = emp_id;
  }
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
  public Employee(Long emp_id, String name, String email, String phone_number, String department, String designation,
		long salary, LocalDate joining_date, String status) {
	super();
	this.emp_id = emp_id;
	this.name = name;
	this.email = email;
	this.phone_number = phone_number;
	this.department = department;
	this.designation = designation;
	this.salary = salary;
	this.joining_date = joining_date;
	this.status = status;
  }
  @Override
  public String toString() {
	return "Employee [emp_id=" + emp_id + ", name=" + name + ", email=" + email + ", phone_number=" + phone_number
			+ ", department=" + department + ", designation=" + designation + ", salary=" + salary + ", joining_date="
			+ joining_date + ", status=" + status + ", getEmp_id()=" + getEmp_id() + ", getName()=" + getName()
			+ ", getEmail()=" + getEmail() + ", getPhone_number()=" + getPhone_number() + ", getDepartment()="
			+ getDepartment() + ", getDesignation()=" + getDesignation() + ", getSalary()=" + getSalary()
			+ ", getJoining_date()=" + getJoining_date() + ", getStatus()=" + getStatus() + ", getClass()=" + getClass()
			+ ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
  }
  
  public Employee() {
	  
  }
  
  public Department getDepartmentDetails() {
	    return departmentDetails;
	}

	public void setDepartmentDetails(Department departmentDetails) {
	    this.departmentDetails = departmentDetails;
	}
}
