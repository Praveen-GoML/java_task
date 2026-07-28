package com.day1.phase4.service;




import com.day1.phase4.entity.Employee;
import com.day1.phase4.exception.EmployeeNotFoundException;
import com.day1.phase4.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class EmployeeService {


    private final EmployeeRepository employeeRepository;


    public EmployeeService(EmployeeRepository employeeRepository) {

        this.employeeRepository = employeeRepository;

    }



    // Create Employee
    public Employee createEmployee(Employee employee) {


        if(employeeRepository.existsById(employee.getId())) {

            throw new RuntimeException(
                    "Employee already exists"
            );

        }


        return employeeRepository.save(employee);

    }



    // Get All Employees
    public List<Employee> getAllEmployees() {


        return employeeRepository.findAll();

    }



    // Get Employee By Id
    public Employee getEmployeeById(Long id) {


        return employeeRepository.findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException(
                                "Employee not found with id: " + id
                        )
                );

    }



    // Update Employee
    public Employee updateEmployee(
            Long id,
            Employee updatedEmployee
    ) {


        Employee existingEmployee =
                getEmployeeById(id);



        existingEmployee.setName(
                updatedEmployee.getName()
        );


        existingEmployee.setEmail(
                updatedEmployee.getEmail()
        );


        existingEmployee.setDepartment(
                updatedEmployee.getDepartment()
        );


        existingEmployee.setSalary(
                updatedEmployee.getSalary()
        );


        return employeeRepository.save(
                existingEmployee
        );

    }



    // Delete Employee
    public void deleteEmployee(Long id) {


        Employee employee =
                getEmployeeById(id);


        employeeRepository.delete(employee);

    }

    public List<Employee> searchByDepartment(String department) {


        return employeeRepository
                .findByDepartment(department);

    }



    public List<Employee> searchByName(String name) {


        return employeeRepository
                .findByNameContainingIgnoreCase(name);

    }


}