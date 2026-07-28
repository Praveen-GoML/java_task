package com.day1.phase4.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


public class EmployeeRequestDTO {


    @NotBlank(message = "Name cannot be empty")
    private String name;


    @Email(message = "Invalid email")
    @NotBlank(message = "Email cannot be empty")
    private String email;


    @NotBlank(message = "Department cannot be empty")
    private String department;


    @NotNull(message = "Salary cannot be null")
    private Double salary;



    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }


    public String getEmail() {
        return email;
    }


    public void setEmail(String email) {
        this.email = email;
    }


    public String getDepartment() {
        return department;
    }


    public void setDepartment(String department) {
        this.department = department;
    }


    public Double getSalary() {
        return salary;
    }


    public void setSalary(Double salary) {
        this.salary = salary;
    }

}