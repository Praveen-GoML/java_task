package com.day1.day2_phase1.service;

import com.day1.day2_phase1.dto.EmployeeRequestDto;
import com.day1.day2_phase1.dto.EmployeeResponseDto;
import com.day1.day2_phase1.entity.Department;
import com.day1.day2_phase1.entity.Employee;
import com.day1.day2_phase1.exception.BadRequestException;
import com.day1.day2_phase1.exception.ResourceNotFoundException;
import com.day1.day2_phase1.repository.DepartmentRepository;
import com.day1.day2_phase1.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private static final Logger log = LoggerFactory.getLogger(EmployeeService.class);

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public EmployeeService(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    public EmployeeResponseDto save(EmployeeRequestDto dto) {
        log.info("Saving new employee with email: {}", dto.getEmail());
        if (employeeRepository.existsByEmail(dto.getEmail())) {
            log.error("Employee with email '{}' already exists", dto.getEmail());
            throw new BadRequestException("Employee with email '" + dto.getEmail() + "' already exists");
        }

        Employee employee = new Employee();
        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setSalary(dto.getSalary());

        if (dto.getDepartmentId() != null) {
            Department department = departmentRepository.findById(dto.getDepartmentId())
                    .orElseThrow(() -> {
                        log.error("Department with ID {} not found", dto.getDepartmentId());
                        return new ResourceNotFoundException("Department with ID " + dto.getDepartmentId() + " not found");
                    });
            employee.setDepartment(department);
        }

        Employee saved = employeeRepository.save(employee);
        log.info("Employee created successfully with ID: {}", saved.getId());
        return mapToResponseDto(saved);
    }

    public List<EmployeeResponseDto> findAll() {
        log.info("Fetching all employees");
        return employeeRepository.findAll().stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    public EmployeeResponseDto findById(Long id) {
        log.info("Fetching employee with ID: {}", id);
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Employee not found with ID: {}", id);
                    return new ResourceNotFoundException("Employee not found with ID: " + id);
                });
        return mapToResponseDto(employee);
    }

    public EmployeeResponseDto update(Long id, EmployeeRequestDto dto) {
        log.info("Updating employee with ID: {}", id);
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Employee not found with ID: {}", id);
                    return new ResourceNotFoundException("Employee not found with ID: " + id);
                });

        if (!employee.getEmail().equals(dto.getEmail()) && employeeRepository.existsByEmail(dto.getEmail())) {
            log.error("Cannot update employee email. Email '{}' is already taken", dto.getEmail());
            throw new BadRequestException("Email '" + dto.getEmail() + "' is already in use");
        }

        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setSalary(dto.getSalary());

        if (dto.getDepartmentId() != null) {
            Department department = departmentRepository.findById(dto.getDepartmentId())
                    .orElseThrow(() -> {
                        log.error("Department with ID {} not found", dto.getDepartmentId());
                        return new ResourceNotFoundException("Department with ID " + dto.getDepartmentId() + " not found");
                    });
            employee.setDepartment(department);
        } else {
            employee.setDepartment(null);
        }

        Employee updated = employeeRepository.save(employee);
        log.info("Employee updated successfully with ID: {}", updated.getId());
        return mapToResponseDto(updated);
    }

    public void deleteById(Long id) {
        log.info("Deleting employee with ID: {}", id);
        if (!employeeRepository.existsById(id)) {
            log.error("Cannot delete. Employee not found with ID: {}", id);
            throw new ResourceNotFoundException("Employee not found with ID: " + id);
        }
        employeeRepository.deleteById(id);
        log.info("Employee deleted successfully with ID: {}", id);
    }

    public EmployeeResponseDto findByEmail(String email) {
        log.info("Searching employee by email: {}", email);
        Employee employee = employeeRepository.findByEmail(email)
                .orElseThrow(() -> {
                    log.error("Employee not found with email: {}", email);
                    return new ResourceNotFoundException("Employee not found with email: " + email);
                });
        return mapToResponseDto(employee);
    }

    public List<EmployeeResponseDto> findByNameContainingIgnoreCase(String name) {
        log.info("Searching employees containing name: {}", name);
        return employeeRepository.findByNameContainingIgnoreCase(name).stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    public EmployeeResponseDto mapToResponseDto(Employee employee) {
        Long deptId = employee.getDepartment() != null ? employee.getDepartment().getId() : null;
        String deptName = employee.getDepartment() != null ? employee.getDepartment().getName() : null;
        return new EmployeeResponseDto(
                employee.getId(),
                employee.getName(),
                employee.getEmail(),
                employee.getSalary(),
                deptId,
                deptName
        );
    }
}
