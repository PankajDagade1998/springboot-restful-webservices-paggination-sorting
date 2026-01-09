package com.example.employee.service;

import java.util.List;

import org.springframework.data.domain.Pageable;

import com.example.employee.entity.Employee;

public interface EmployeeService {

	Employee createEmployee(Employee employee);

	List<Employee> getEmployees(Pageable pageable);

	List<Employee> getEmployees1(Pageable pageable);

}
