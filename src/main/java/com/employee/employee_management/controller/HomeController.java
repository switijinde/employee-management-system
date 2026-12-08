package com.employee.employee_management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.employee.employee_management.dto.EmployeeDTO;
import com.employee.employee_management.dto.EmployeePatchDTO;
import com.employee.employee_management.entity.Department;
import com.employee.employee_management.entity.Employee;
import com.employee.employee_management.service.EmployeeService;

import jakarta.validation.Valid;



@RestController
public class HomeController {
	@Autowired
	EmployeeService employeeService;
	
	@GetMapping("/home")
    public String home(){
    	return "Hello";
    }
	
	//for Register
	@PostMapping("/add")
	public Employee addEmployee(@Valid @RequestBody EmployeeDTO dto) {
		Employee e = new Employee();
		
		e.setName(dto.getName());
		e.setEmail(dto.getEmail());
		e.setPhone_number(dto.getPhone_number());
		e.setDepartment(dto.getDepartment());
		e.setDesignation(dto.getDesignation());
		e.setSalary(dto.getSalary());
		e.setJoining_date(dto.getJoining_date());
		e.setStatus(dto.getStatus());
		e.setDepartment(dto.getDepartment());
		
		if (dto.getDepartmentId() != null) {
		    Department department = new Department();
		    department.setDepartmentId(dto.getDepartmentId());
		    e.setDepartmentDetails(department);
		}
		
		return employeeService.reg(e);
	}
	
	//for display all employee
	@GetMapping("/employee")
	List<Employee> displayEmployee(){
		return employeeService.displayall();
	}
	
	//display by ID
		@GetMapping("/employee/emp_id/{emp_id}")
		public Employee displayEmpById(@PathVariable("emp_id") Long emp_id){
			return employeeService.findById(emp_id);
		}
		
	//display by name
	@GetMapping("/employee/name/{name}")
	public Employee displayEmpByName(@PathVariable("name") String name){
		return employeeService.findByName(name);
	}
	
	//display by department wise
	@GetMapping("/employee/department/{department}")
	public List<Employee> displayEmpByDepartment(@PathVariable("department") String department){
		return employeeService.findByDepartment(department);
	}
		
	@PutMapping("/employee/{emp_id}")
	public ResponseEntity<Employee> updateEmployee(
	        @PathVariable Long emp_id,
	        @Valid @RequestBody EmployeeDTO dto) {

	    Employee e = new Employee();

	    e.setName(dto.getName());
	    e.setEmail(dto.getEmail());
	    e.setPhone_number(dto.getPhone_number());
	    e.setDepartment(dto.getDepartment());
	    e.setDesignation(dto.getDesignation());
	    e.setSalary(dto.getSalary());
	    e.setJoining_date(dto.getJoining_date());
	    e.setStatus(dto.getStatus());

	    Employee updated = employeeService.updateEmployee(emp_id, e);

	    return ResponseEntity.ok(updated);
	}
	
	@PatchMapping("/employee/{emp_id}")
	public ResponseEntity<Employee> patchEmployee(
	        @PathVariable Long emp_id,
	        @Valid @RequestBody EmployeePatchDTO dto) {

	    Employee updated = employeeService.patchEmployee(emp_id, dto);

	    return ResponseEntity.ok(updated);
	}
	
	@DeleteMapping("/employee/{emp_id}")
	public ResponseEntity<String> deleteEmployee(@PathVariable Long emp_id) {

	    employeeService.deleteEmployee(emp_id);

	    return ResponseEntity.ok("Employee deleted successfully!");
	}
	
	@GetMapping("/employee/by-department-id/{departmentId}")
	public ResponseEntity<List<Employee>> getEmployeesByDepartment(
	        @PathVariable Long departmentId) {

	    List<Employee> employees =
	            employeeService.getEmployeesByDepartment(departmentId);

	    return ResponseEntity.ok(employees);
	}
	
}
