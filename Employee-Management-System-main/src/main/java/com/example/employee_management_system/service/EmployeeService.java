package com.example.employee_management_system.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.employee_management_system.entity.Employee;
import com.example.employee_management_system.repository.EmployeeRepository;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public Employee addEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(
                        "Employee not found with ID: " + id));
    }

    public Employee updateEmployee(Long id, Employee employee) {

        Employee existingEmployee = getEmployeeById(id);

        existingEmployee.setEmployeeCode(employee.getEmployeeCode());
        existingEmployee.setName(employee.getName());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setPhone(employee.getPhone());
        existingEmployee.setDesignation(employee.getDesignation());
        existingEmployee.setDepartment(employee.getDepartment());
        existingEmployee.setSalary(employee.getSalary());

        return employeeRepository.save(existingEmployee);
    }

    public void deleteEmployee(Long id) {

        Employee employee = getEmployeeById(id);

        employeeRepository.delete(employee);
    }

    // Custom JPQL query methods

    public List<Employee> searchEmployeesByName(String name) {
        return employeeRepository.searchByName(name);
    }

    public List<Employee> getEmployeesByDepartment(String department) {
        return employeeRepository.searchByDepartment(department);
    }

    public List<Employee> getEmployeesByMaximumSalary(Double salary) {
        return employeeRepository.searchByMaximumSalary(salary);
    }

    public Employee getEmployeeByCode(String employeeCode) {

        Employee employee = employeeRepository.searchByEmployeeCode(employeeCode);

        if (employee == null) {
            throw new EmployeeNotFoundException(
                    "Employee not found with code: " + employeeCode);
        }

        return employee;
    }
}
