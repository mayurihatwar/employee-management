package com.example.service;


import com.example.entity.Employee;
import org.springframework.data.domain.Page;

public interface EmployeeService {

    Employee saveEmployee(Employee employee);

    Page<Employee> getAllEmployees(int page, int size, String sortBy);

    Employee getEmployeeById(Long id);

    Employee updateEmployee(Long id, Employee employee);

    void deleteEmployee(Long id);

}
