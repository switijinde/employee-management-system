
package com.employee.employee_management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.employee.employee_management.entity.Department;
import com.employee.employee_management.repository.DepartmentRepository;
import com.employee.employee_management.repository.EmployeeRepository;
import com.employee.employee_management.exception.DepartmentHasEmployeesException;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;

    // Constructor Injection
    public DepartmentService(
            DepartmentRepository departmentRepository,
            EmployeeRepository employeeRepository) {

        this.departmentRepository = departmentRepository;
        this.employeeRepository = employeeRepository;
    }

    // Add Department
    public Department addDepartment(Department department) {
        return departmentRepository.save(department);
    }

    // Get All Departments
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    // Get Department By ID
    public Department getDepartmentById(Long departmentId) {
        return departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException(
                        "Department not found with id: " + departmentId
                ));
    }

    // Update Department
    public Department updateDepartment(
            Long departmentId,
            Department updatedDepartment) {

        Department existingDepartment = getDepartmentById(departmentId);

        existingDepartment.setDepartmentName(updatedDepartment.getDepartmentName());
        existingDepartment.setDescription(updatedDepartment.getDescription());
        existingDepartment.setDepartmentHead(updatedDepartment.getDepartmentHead());
        existingDepartment.setStatus(updatedDepartment.getStatus());

        return departmentRepository.save(existingDepartment);
    }

    // Delete Department
 // Delete Department with Employee Validation
    public void deleteDepartment(Long departmentId) {

        Department department = getDepartmentById(departmentId);

        if (employeeRepository.existsEmployeesByDepartmentId(departmentId)) {
            throw new DepartmentHasEmployeesException(
                "Cannot delete department! Employees are assigned to this department."
            );
        }

        departmentRepository.delete(department);
    }
}
