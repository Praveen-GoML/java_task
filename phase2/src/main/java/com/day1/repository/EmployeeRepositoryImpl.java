package com.day1.repository;




import com.day1.model.Employee;

import java.util.ArrayList;
import java.util.List;


public class EmployeeRepositoryImpl implements EmployeeRepository {


    private final List<Employee> employees = new ArrayList<>();


    @Override
    public void save(Employee employee) {

        employees.add(employee);

    }


    @Override
    public List<Employee> findAll() {

        return employees;

    }

}