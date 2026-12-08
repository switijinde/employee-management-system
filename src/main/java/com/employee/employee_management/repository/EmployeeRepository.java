package com.employee.employee_management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.employee.employee_management.entity.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

	Employee findByName(String name);
    
	List<Employee> findByDepartment(String department);
	
	//check duplicate email
	//boolean existsByEmail(String email);
	@Query("SELECT CASE WHEN COUNT(e) > 0 THEN true ELSE false END FROM Employee e WHERE e.email = :email")
	boolean checkEmailExists(@Param("email") String email);

	
	List<Employee> findByDepartmentDetails_DepartmentId(Long departmentId);
	
	@Query("SELECT CASE WHEN COUNT(e) > 0 THEN true ELSE false END " +
		       "FROM Employee e WHERE e.departmentDetails.departmentId = :departmentId")
		boolean existsEmployeesByDepartmentId(
		        @Param("departmentId") Long departmentId);
}
