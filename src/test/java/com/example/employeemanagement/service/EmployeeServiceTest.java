package com.example.employeemanagement.service;

import com.example.employeemanagement.exception.EmployeeNotFoundException;
import com.example.employeemanagement.model.Employee;
import com.example.employeemanagement.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;

    @Test
    void getAllEmployees_ReturnList() {
        List<Employee> employees = List.of(
                new Employee(1L, "Nguyen Van A", "Engineering", 15000000.0),
                new Employee(2L, "Tran Thi B", "Human Resources", 12000000.0)
        );

        when(employeeRepository.findAll()).thenReturn(employees);

        List<Employee> result = employeeService.getAllEmployees();

        assertFalse(result.isEmpty());
        assertEquals(2, result.size());
        verify(employeeRepository, times(1)).findAll();
    }

    @Test
    void getById_Found() {
        Employee employee = new Employee(1L, "Nguyen Van A", "Engineering", 15000000.0);

        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));

        Employee result = employeeService.getEmployeeById(1L);

        assertEquals(1L, result.getId());
        assertEquals("Nguyen Van A", result.getFullName());
        verify(employeeRepository, times(1)).findById(1L);
    }

    @Test
    void getById_NotFound_ThrowException() {
        when(employeeRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(EmployeeNotFoundException.class, () -> {
            employeeService.getEmployeeById(99L);
        });

        verify(employeeRepository, times(1)).findById(99L);
    }

    @Test
    void addEmployee_Success() {
        Employee input = new Employee(null, "Nguyen Van F", "IT", 16000000.0);
        Employee saved = new Employee(6L, "Nguyen Van F", "IT", 16000000.0);

        when(employeeRepository.save(input)).thenReturn(saved);

        Employee result = employeeService.addEmployee(input);

        assertEquals(6L, result.getId());
        assertEquals("Nguyen Van F", result.getFullName());
        verify(employeeRepository, times(1)).save(input);
    }

    @Test
    void deleteEmployee_RemovesCorrectElement() {
        Employee employee = new Employee(1L, "Nguyen Van A", "Engineering", 15000000.0);

        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));

        employeeService.deleteEmployee(1L);

        verify(employeeRepository, times(1)).findById(1L);
        verify(employeeRepository, times(1)).delete(employee);
    }
}