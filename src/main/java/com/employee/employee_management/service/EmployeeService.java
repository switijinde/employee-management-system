package com.employee.employee_management.service;

import java.util.List;
import com.employee.employee_management.repository.DepartmentRepository;

import com.employee.employee_management.exception.DuplicateEmailException;
import com.employee.employee_management.exception.EmployeeNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;


import com.employee.employee_management.dto.EmployeePatchDTO;
import com.employee.employee_management.entity.Department;
import com.employee.employee_management.entity.Employee;
import com.employee.employee_management.repository.EmployeeRepository;

@Service
public class EmployeeService {
	  private final EmployeeRepository employeeRepository;
	  
	  private final DepartmentRepository departmentRepository;

	  //Constructor Injection
	  public EmployeeService(
		        EmployeeRepository employeeRepository,
		        DepartmentRepository departmentRepository) {

		    this.employeeRepository = employeeRepository;
		    this.departmentRepository = departmentRepository;
		}

	  //Register employee
	  public Employee reg(Employee e) {

		    if (employeeRepository.checkEmailExists(e.getEmail())) {
		        throw new DuplicateEmailException("Email already exists!");
		    }

		    if (e.getDepartmentDetails() != null &&
		        e.getDepartmentDetails().getDepartmentId() != null) {

		        Department department = departmentRepository
		                .findById(e.getDepartmentDetails().getDepartmentId())
		                .orElseThrow(() -> new RuntimeException(
		                        "Department not found!"
		                ));

		        e.setDepartmentDetails(department);
		    }

		    return employeeRepository.save(e);
		}
      //display all employee
	  public List<Employee> displayall() {
		// TODO Auto-generated method stub
		return employeeRepository.findAll();
	  }


      //display by name
	  public Employee findByName(String name) {
		// TODO Auto-generated method stub
		return employeeRepository.findByName(name);
	  }

	  //display by department wise
	  public List<Employee> findByDepartment(String department) {
		// TODO Auto-generated method stub
		return employeeRepository.findByDepartment(department);
	  }

	  public Employee findById(Long emp_id) {
		    return employeeRepository.findById(emp_id)
		        .orElseThrow(() -> new EmployeeNotFoundException(
		            "Employee not found with id: " + emp_id
		        ));
		}
	  
	// Update complete employee
	  public Employee updateEmployee(Long emp_id, Employee updatedEmployee) {

	      Employee existingEmployee = findById(emp_id);

	      existingEmployee.setName(updatedEmployee.getName());
	      existingEmployee.setEmail(updatedEmployee.getEmail());
	      existingEmployee.setPhone_number(updatedEmployee.getPhone_number());
	      existingEmployee.setDepartment(updatedEmployee.getDepartment());
	      existingEmployee.setDesignation(updatedEmployee.getDesignation());
	      existingEmployee.setSalary(updatedEmployee.getSalary());
	      existingEmployee.setJoining_date(updatedEmployee.getJoining_date());
	      existingEmployee.setStatus(updatedEmployee.getStatus());

	      return employeeRepository.save(existingEmployee);
	  }     
	  
	// Partial update employee
	  public Employee patchEmployee(Long emp_id, EmployeePatchDTO dto) {

	      Employee existingEmployee = findById(emp_id);

	      if (dto.getDepartment() != null) {
	          existingEmployee.setDepartment(dto.getDepartment());
	      }

	      if (dto.getSalary() != null) {
	          existingEmployee.setSalary(dto.getSalary());
	      }

	      if (dto.getStatus() != null) {
	          existingEmployee.setStatus(dto.getStatus());
	      }

	      return employeeRepository.save(existingEmployee);
	  }
	  
	  public void deleteEmployee(Long emp_id) {
		    Employee employee = findById(emp_id);
		    employeeRepository.delete(employee);
		}
	  
	  public List<Employee> getEmployeesByDepartment(Long departmentId) {

		    return employeeRepository
		            .findByDepartmentDetails_DepartmentId(departmentId);
		}
}
