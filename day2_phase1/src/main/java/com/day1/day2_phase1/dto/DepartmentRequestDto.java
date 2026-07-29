package com.day1.day2_phase1.dto;

import jakarta.validation.constraints.NotBlank;

public class DepartmentRequestDto {

    @NotBlank(message = "Department name is required")
    private String name;

    @NotBlank(message = "Location is required")
    private String location;

    public DepartmentRequestDto() {
    }

    public DepartmentRequestDto(String name, String location) {
        this.name = name;
        this.location = location;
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
}
