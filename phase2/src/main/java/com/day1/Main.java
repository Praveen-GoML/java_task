package com.day1;


import com.day1.model.Employee;
import com.day1.repository.EmployeeRepository;
import com.day1.repository.EmployeeRepositoryImpl;
import com.day1.service.EmailService;
import com.day1.service.EmployeeService;


public class Main {


    public static void main(String[] args) {


        // Creating repository implementation

        EmployeeRepository repository =
                new EmployeeRepositoryImpl();



        // Dependency Injection

        EmployeeService employeeService =
                new EmployeeService(repository);



        EmailService emailService =
                new EmailService();



        // Creating employees

        Employee employee1 =
                new Employee(
                        1L,
                        "Le",
                        "Backend",
                        50000
                );


        Employee employee2 =
                new Employee(
                        2L,
                        "Praveen",
                        "Java",
                        60000
                );



        // Save employees

        employeeService.addEmployee(employee1);

        employeeService.addEmployee(employee2);



        System.out.println(
                "\n---- Employee List ----"
        );


        employeeService.displayEmployees();





        System.out.println(
                "\n---- Email Notification ----"
        );


        emailService.sendEmail(employee1);


    }

}