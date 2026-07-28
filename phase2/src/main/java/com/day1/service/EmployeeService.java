package com.day1.service;




import com.day1.model.Employee;
import com.day1.repository.EmployeeRepository;

import java.util.List;


public class EmployeeService {


    private final EmployeeRepository employeeRepository;


    // Dependency Injection through constructor
    public EmployeeService(EmployeeRepository employeeRepository) {

        this.employeeRepository = employeeRepository;

    }



    public void addEmployee(Employee employee) {

        employeeRepository.save(employee);

        System.out.println("Employee saved successfully");

    }



    public void displayEmployees() {

        List<Employee> employees = employeeRepository.findAll();


        employees.forEach(System.out::println);

    }

}