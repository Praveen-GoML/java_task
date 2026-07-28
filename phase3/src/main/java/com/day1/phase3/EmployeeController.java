package com.day1.phase3;




import com.day1.phase3.model.Employee;
import com.day1.phase3.service.EmployeeService;

import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/employees")
public class EmployeeController {


    private final EmployeeService employeeService;



    // Constructor Dependency Injection
    public EmployeeController(EmployeeService employeeService) {

        this.employeeService = employeeService;

    }



    @GetMapping("/hello")
    public String hello() {

        return employeeService.greeting();

    }



    @GetMapping("/details")
    public Employee getEmployee() {

        return employeeService.getEmployeeDetails();

    }



    @GetMapping("/add")
    public String addition(
            @RequestParam int a,
            @RequestParam int b
    ) {

        return employeeService.calculateAddition(a, b);

    }


}