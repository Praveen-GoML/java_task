package com.day1.phase3.service;



import com.day1.phase3.model.Employee;
import org.springframework.stereotype.Service;



@Service
public class EmployeeService {



    public String greeting() {

        return "Welcome to Spring Boot Employee Application";

    }



    public Employee getEmployeeDetails() {


        return new Employee(
                1L,
                "Leo",
                "Backend",
                50000
        );


    }



    public String calculateAddition(int a, int b) {


        int result = a + b;


        return "Addition result: " + result;

    }


}