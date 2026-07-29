package com.day1.day2_phase1.dto;

public class DepartmentResponseDto {

    private Long id;
    private String name;
    private String location;
    private int employeeCount;

    public DepartmentResponseDto() {
    }

    public DepartmentResponseDto(Long id, String name, String location, int employeeCount) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.employeeCount = employeeCount;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getEmployeeCount() {
        return employeeCount;
    }

    public void setEmployeeCount(int employeeCount) {
        this.employeeCount = employeeCount;
    }
}
