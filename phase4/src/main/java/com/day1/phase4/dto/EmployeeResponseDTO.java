package com.day1.phase4.dto;


import com.day1.phase4.entity.Employee;


public class EmployeeResponseDTO {


    private Long id;

    private String name;

    private String email;

    private String department;

    private Double salary;



    public EmployeeResponseDTO(Employee employee) {

        this.id = employee.getId();
        this.name = employee.getName();
        this.email = employee.getEmail();
        this.department = employee.getDepartment();
        this.salary = employee.getSalary();

    }



    public Long getId() {
        return id;
    }


    public String getName() {
        return name;
    }


    public String getEmail() {
        return email;
    }


    public String getDepartment() {
        return department;
    }


    public Double getSalary() {
        return salary;
    }

}