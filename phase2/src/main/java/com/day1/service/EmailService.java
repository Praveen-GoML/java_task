package com.day1.service;



import com.day1.model.Employee;


public class EmailService {


    public void sendEmail(Employee employee) {


        System.out.println(
                "Email sent to employee: "
                        + employee.getName()
        );


    }

}