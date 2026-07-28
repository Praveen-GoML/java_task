package com.day1.phase4.repository;


import com.day1.phase4.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;



@Repository
public interface EmployeeRepository
        extends JpaRepository<Employee, Long> {


    List<Employee> findByDepartment(String department);


    List<Employee> findByNameContainingIgnoreCase(String name);


}