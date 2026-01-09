package com.example.employee.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.employee.entity.Employee;
import com.example.employee.repository.EmployeeRepository;



@Service
public class EmployeeServiceImpl implements EmployeeService {
	
	@Autowired private EmployeeRepository employeeRepository;

	@Override
	public Employee createEmployee(Employee employee) {
		Employee savedEmp = employeeRepository.save(employee);
		return savedEmp;
	}

	@Override
	public List<Employee> getEmployees(Pageable pageable) {
		List<Employee> pages = employeeRepository.findAll(pageable).getContent();
		return pages;
	}

	@Override
	public List<Employee> getEmployees1(Pageable pageable) {
		List<Employee> pages1 = employeeRepository.findAll(pageable).getContent();
		return pages1;
	}

}
