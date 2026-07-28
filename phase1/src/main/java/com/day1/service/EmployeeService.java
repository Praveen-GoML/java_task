package com.day1.service;



import com.day1.model.Employee;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


public class EmployeeService {


    private final List<Employee> employees = new ArrayList<>();



    public void addEmployee(Employee employee) {

        employees.add(employee);

        System.out.println("Employee added successfully");

    }


    public List<Employee> getAllEmployees() {

        return employees;

    }


    public boolean updateEmployee(Long id, String name,
                                  String department,
                                  double salary,
                                  String email) {


        Optional<Employee> employeeOptional = employees.stream()
                .filter(emp -> emp.getId().equals(id))
                .findFirst();


        if(employeeOptional.isPresent()) {

            Employee employee = employeeOptional.get();

            employee.setName(name);
            employee.setDepartment(department);
            employee.setSalary(salary);
            employee.setEmail(email);

            return true;
        }


        return false;

    }



    public boolean deleteEmployee(Long id) {


        return employees.removeIf(
                employee -> employee.getId().equals(id)
        );

    }




    public List<Employee> searchByName(String name) {


        return employees.stream()
                .filter(employee ->
                        employee.getName()
                                .equalsIgnoreCase(name))
                .collect(Collectors.toList());

    }




    public List<Employee> searchByDepartment(String department) {


        return employees.stream()
                .filter(employee ->
                        employee.getDepartment()
                                .equalsIgnoreCase(department))
                .collect(Collectors.toList());

    }




    public List<Employee> searchBySalary(double salary) {


        return employees.stream()
                .filter(employee ->
                        employee.getSalary() >= salary)
                .collect(Collectors.toList());

    }

}