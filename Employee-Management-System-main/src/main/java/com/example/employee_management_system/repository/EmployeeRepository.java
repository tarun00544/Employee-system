package com.example.employee_management_system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.employee_management_system.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Search employee by name using JPQL
    @Query("SELECT e FROM Employee e WHERE LOWER(e.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Employee> searchByName(@Param("name") String name);

    // Find employees by department using JPQL
    @Query("SELECT e FROM Employee e WHERE LOWER(e.department) = LOWER(:department)")
    List<Employee> searchByDepartment(@Param("department") String department);

    // Find employees whose salary is less than or equal to given amount
    @Query("SELECT e FROM Employee e WHERE e.salary <= :salary")
    List<Employee> searchByMaximumSalary(@Param("salary") Double salary);

    // Find employee using employee code
    @Query("SELECT e FROM Employee e WHERE LOWER(e.employeeCode) = LOWER(:code)")
    Employee searchByEmployeeCode(@Param("code") String code);
}
