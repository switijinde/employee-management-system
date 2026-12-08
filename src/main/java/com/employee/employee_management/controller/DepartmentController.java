
package com.employee.employee_management.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.employee.employee_management.entity.Department;
import com.employee.employee_management.service.DepartmentService;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;

@RestController
@RequestMapping("/department")
public class DepartmentController {

    private final DepartmentService departmentService;

    // Constructor Injection
    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    // Add Department
    @PostMapping("/add")
    public ResponseEntity<Department> addDepartment(
            @RequestBody Department department) {

        Department saved = departmentService.addDepartment(department);

        return ResponseEntity.ok(saved);
    }

    // Get All Departments
    @GetMapping
    public ResponseEntity<List<Department>> getAllDepartments() {

        return ResponseEntity.ok(
                departmentService.getAllDepartments()
        );
    }

    // Get Department By ID
    @GetMapping("/{departmentId}")
    public ResponseEntity<Department> getDepartmentById(
            @PathVariable Long departmentId) {

        return ResponseEntity.ok(
                departmentService.getDepartmentById(departmentId)
        );
    }
    
    @PutMapping("/{departmentId}")
    public ResponseEntity<Department> updateDepartment(
            @PathVariable Long departmentId,
            @RequestBody Department department) {

        Department updated = departmentService.updateDepartment(
                departmentId, department
        );

        return ResponseEntity.ok(updated);
    }
    
    @DeleteMapping("/{departmentId}")
    public ResponseEntity<String> deleteDepartment(
            @PathVariable Long departmentId) {

        departmentService.deleteDepartment(departmentId);

        return ResponseEntity.ok("Department deleted successfully!");
    }
}
