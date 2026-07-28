package com.day1.phase4.controller;



import com.day1.phase4.dto.EmployeeRequestDTO;
import com.day1.phase4.dto.EmployeeResponseDTO;
import com.day1.phase4.entity.Employee;
import com.day1.phase4.service.EmployeeService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
@RequestMapping("/employees")
public class EmployeeController {



    private final EmployeeService employeeService;



    public EmployeeController(EmployeeService employeeService) {

        this.employeeService = employeeService;

    }






        @PostMapping
        public ResponseEntity<EmployeeResponseDTO> createEmployee(
                @Valid @RequestBody EmployeeRequestDTO request
) {


            Employee employee = new Employee();

            employee.setName(request.getName());

            employee.setEmail(request.getEmail());

            employee.setDepartment(request.getDepartment());

            employee.setSalary(request.getSalary());


            Employee saved =
                    employeeService.createEmployee(employee);



            return new ResponseEntity<>(
                    new EmployeeResponseDTO(saved),
                    HttpStatus.CREATED
            );

        }






    // GET ALL EMPLOYEES
    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {


        return ResponseEntity.ok(
                employeeService.getAllEmployees()
        );

    }

    @GetMapping("/search")
    public ResponseEntity<List<Employee>> searchEmployees(
            @RequestParam String department
    ) {


        return ResponseEntity.ok(
                employeeService.searchByDepartment(department)
        );

    }




    // GET EMPLOYEE BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(
            @PathVariable Long id
    ) {


        return ResponseEntity.ok(
                employeeService.getEmployeeById(id)
        );

    }





    // UPDATE EMPLOYEE
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(
            @PathVariable Long id,
            @RequestBody Employee employee
    ) {


        Employee updatedEmployee =
                employeeService.updateEmployee(
                        id,
                        employee
                );


        return ResponseEntity.ok(
                updatedEmployee
        );

    }





    // DELETE EMPLOYEE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(
            @PathVariable Long id
    ) {


        employeeService.deleteEmployee(id);


        return ResponseEntity.ok(
                "Employee deleted successfully"
        );

    }


}