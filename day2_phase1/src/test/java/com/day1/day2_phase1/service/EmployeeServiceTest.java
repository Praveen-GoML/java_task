package com.day1.day2_phase1.service;

import com.day1.day2_phase1.dto.EmployeeRequestDto;
import com.day1.day2_phase1.dto.EmployeeResponseDto;
import com.day1.day2_phase1.entity.Department;
import com.day1.day2_phase1.entity.Employee;
import com.day1.day2_phase1.exception.BadRequestException;
import com.day1.day2_phase1.exception.ResourceNotFoundException;
import com.day1.day2_phase1.repository.DepartmentRepository;
import com.day1.day2_phase1.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private DepartmentRepository departmentRepository;

    @InjectMocks
    private EmployeeService employeeService;

    private Employee employee;
    private Department department;
    private EmployeeRequestDto requestDto;

    @BeforeEach
    void setUp() {
        department = new Department(1L, "Engineering", "Building A");
        employee = new Employee(1L, "Alice Smith", "alice@example.com", 75000.0, department);
        requestDto = new EmployeeRequestDto("Alice Smith", "alice@example.com", 75000.0, 1L);
    }

    @Test
    @DisplayName("Should successfully save an employee")
    void testSaveEmployee_Success() {
        when(employeeRepository.existsByEmail(requestDto.getEmail())).thenReturn(false);
        when(departmentRepository.findById(1L)).thenReturn(Optional.of(department));
        when(employeeRepository.save(any(Employee.class))).thenReturn(employee);

        EmployeeResponseDto response = employeeService.save(requestDto);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("Alice Smith", response.getName());
        assertEquals("alice@example.com", response.getEmail());
        assertEquals(75000.0, response.getSalary());
        assertEquals(1L, response.getDepartmentId());
        assertEquals("Engineering", response.getDepartmentName());

        verify(employeeRepository, times(1)).existsByEmail(requestDto.getEmail());
        verify(departmentRepository, times(1)).findById(1L);
        verify(employeeRepository, times(1)).save(any(Employee.class));
    }

    @Test
    @DisplayName("Should throw BadRequestException when email already exists during save")
    void testSaveEmployee_DuplicateEmail() {
        when(employeeRepository.existsByEmail(requestDto.getEmail())).thenReturn(true);

        assertThrows(BadRequestException.class, () -> employeeService.save(requestDto));

        verify(employeeRepository, times(1)).existsByEmail(requestDto.getEmail());
        verify(employeeRepository, never()).save(any(Employee.class));
    }

    @Test
    @DisplayName("Should successfully retrieve employee by ID")
    void testGetEmployeeById_Success() {
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));

        EmployeeResponseDto response = employeeService.findById(1L);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("Alice Smith", response.getName());

        verify(employeeRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Should throw ResourceNotFoundException when employee ID does not exist")
    void testGetEmployeeById_NotFound() {
        when(employeeRepository.findById(99L)).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> employeeService.findById(99L)
        );

        assertTrue(exception.getMessage().contains("Employee not found with ID: 99"));
        verify(employeeRepository, times(1)).findById(99L);
    }

    @Test
    @DisplayName("Should successfully delete employee by ID")
    void testDeleteEmployee_Success() {
        when(employeeRepository.existsById(1L)).thenReturn(true);
        doNothing().when(employeeRepository).deleteById(1L);

        assertDoesNotThrow(() -> employeeService.deleteById(1L));

        verify(employeeRepository, times(1)).existsById(1L);
        verify(employeeRepository, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("Should throw ResourceNotFoundException when deleting non-existent employee")
    void testDeleteEmployee_NotFound() {
        when(employeeRepository.existsById(99L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> employeeService.deleteById(99L));

        verify(employeeRepository, times(1)).existsById(99L);
        verify(employeeRepository, never()).deleteById(99L);
    }
}
