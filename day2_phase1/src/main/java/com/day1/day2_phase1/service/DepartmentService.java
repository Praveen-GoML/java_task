package com.day1.day2_phase1.service;

import com.day1.day2_phase1.dto.DepartmentRequestDto;
import com.day1.day2_phase1.dto.DepartmentResponseDto;
import com.day1.day2_phase1.entity.Department;
import com.day1.day2_phase1.exception.BadRequestException;
import com.day1.day2_phase1.exception.ResourceNotFoundException;
import com.day1.day2_phase1.repository.DepartmentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DepartmentService {

    private static final Logger log = LoggerFactory.getLogger(DepartmentService.class);

    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    public DepartmentResponseDto createDepartment(DepartmentRequestDto dto) {
        log.info("Creating new department: {}", dto.getName());
        if (departmentRepository.existsByName(dto.getName())) {
            log.error("Department with name '{}' already exists", dto.getName());
            throw new BadRequestException("Department with name '" + dto.getName() + "' already exists");
        }

        Department department = new Department();
        department.setName(dto.getName());
        department.setLocation(dto.getLocation());

        Department saved = departmentRepository.save(department);
        log.info("Successfully created department with ID: {}", saved.getId());
        return mapToResponseDto(saved);
    }

    public List<DepartmentResponseDto> getAllDepartments() {
        log.info("Fetching all departments");
        return departmentRepository.findAll().stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    public DepartmentResponseDto getDepartmentById(Long id) {
        log.info("Fetching department with ID: {}", id);
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Department not found with ID: {}", id);
                    return new ResourceNotFoundException("Department not found with ID: " + id);
                });
        return mapToResponseDto(department);
    }

    public DepartmentResponseDto updateDepartment(Long id, DepartmentRequestDto dto) {
        log.info("Updating department with ID: {}", id);
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Department not found with ID: {}", id);
                    return new ResourceNotFoundException("Department not found with ID: " + id);
                });

        department.setName(dto.getName());
        department.setLocation(dto.getLocation());

        Department updated = departmentRepository.save(department);
        log.info("Successfully updated department ID: {}", id);
        return mapToResponseDto(updated);
    }

    public void deleteDepartment(Long id) {
        log.info("Deleting department with ID: {}", id);
        if (!departmentRepository.existsById(id)) {
            log.error("Cannot delete. Department not found with ID: {}", id);
            throw new ResourceNotFoundException("Department not found with ID: " + id);
        }
        departmentRepository.deleteById(id);
        log.info("Successfully deleted department ID: {}", id);
    }

    public DepartmentResponseDto mapToResponseDto(Department department) {
        return new DepartmentResponseDto(
                department.getId(),
                department.getName(),
                department.getLocation(),
                department.getEmployees() != null ? department.getEmployees().size() : 0
        );
    }
}
