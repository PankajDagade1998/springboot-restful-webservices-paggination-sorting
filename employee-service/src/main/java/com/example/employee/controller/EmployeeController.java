package com.example.employee.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.SortDefault;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.employee.entity.Employee;
import com.example.employee.service.EmployeeService;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {

	@Autowired private EmployeeService employeeService;
	
	
	//http://localhost:8080/api/employee
	@PostMapping
	public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {		
		Employee savedEmployee = employeeService.createEmployee(employee);
		return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
	}
	
	//http://localhost:8080/api/employee/employees?pageNo=2&pageSize=4
	@GetMapping("/employees")
	public ResponseEntity<List<Employee>> getEmployees(
			@RequestParam(required = false, defaultValue = "1") int pageNo,
			@RequestParam(required = false, defaultValue = "4") int pageSize
			)
	{
		    Pageable pageable = PageRequest.of(pageNo-1, pageSize);
		    List<Employee> listOfEmps = employeeService.getEmployees(pageable);
		    return new ResponseEntity<>(listOfEmps, HttpStatus.OK);
	}
	
	@GetMapping("/listemployees")
	public ResponseEntity<List<Employee>> getEmployees(
			@RequestParam(required = false, defaultValue = "1") int pageNo,
			@RequestParam(required = false, defaultValue = "4") int pageSize,
			@RequestParam(required = false, defaultValue = "id") String sortBy,
			@RequestParam(required = false, defaultValue = "asc") String sortDir
			
			)
	{
		Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
		
		Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
		List<Employee> listOfEmps = employeeService.getEmployees1(pageable);	
		return new ResponseEntity<List<Employee>>(listOfEmps, HttpStatus.OK);
	}
	
	
}
