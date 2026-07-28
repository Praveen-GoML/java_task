package com.day1.repository;



import com.day1.model.Employee;

import java.util.List;


public interface EmployeeRepository {


    void save(Employee employee);


    List<Employee> findAll();


}