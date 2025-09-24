package com.fitness.tracker.service;

import com.fitness.tracker.model.Employee;
import com.fitness.tracker.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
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

    private Employee testEmployee;

    @BeforeEach
    void setUp() {
        testEmployee = new Employee("John Doe", "john@test.com", "Engineering", "Weight Loss", 180.0, 160.0, 15);
        testEmployee.setId(1L);
    }

    @Test
    void getAllEmployees_ShouldReturnAllEmployees() {
        // Arrange
        List<Employee> employees = Arrays.asList(testEmployee);
        when(employeeRepository.findAll()).thenReturn(employees);

        // Act
        List<Employee> result = employeeService.getAllEmployees();

        // Assert
        assertEquals(1, result.size());
        assertEquals("John Doe", result.get(0).getName());
        verify(employeeRepository).findAll();
    }

    @Test
    void getEmployeeById_WhenEmployeeExists_ShouldReturnEmployee() {
        // Arrange
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(testEmployee));

        // Act
        Optional<Employee> result = employeeService.getEmployeeById(1L);

        // Assert
        assertTrue(result.isPresent());
        assertEquals("John Doe", result.get().getName());
        verify(employeeRepository).findById(1L);
    }

    @Test
    void getEmployeeById_WhenEmployeeNotExists_ShouldReturnEmpty() {
        // Arrange
        when(employeeRepository.findById(1L)).thenReturn(Optional.empty());

        // Act
        Optional<Employee> result = employeeService.getEmployeeById(1L);

        // Assert
        assertFalse(result.isPresent());
        verify(employeeRepository).findById(1L);
    }

    @Test
    void createEmployee_WhenEmailNotExists_ShouldCreateEmployee() {
        // Arrange
        when(employeeRepository.existsByEmail("john@test.com")).thenReturn(false);
        when(employeeRepository.save(testEmployee)).thenReturn(testEmployee);

        // Act
        Employee result = employeeService.createEmployee(testEmployee);

        // Assert
        assertEquals("John Doe", result.getName());
        verify(employeeRepository).existsByEmail("john@test.com");
        verify(employeeRepository).save(testEmployee);
    }

    @Test
    void createEmployee_WhenEmailExists_ShouldThrowException() {
        // Arrange
        when(employeeRepository.existsByEmail("john@test.com")).thenReturn(true);

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            employeeService.createEmployee(testEmployee);
        });

        assertTrue(exception.getMessage().contains("already exists"));
        verify(employeeRepository).existsByEmail("john@test.com");
        verify(employeeRepository, never()).save(testEmployee);
    }

    @Test
    void updateEmployee_WhenEmployeeExists_ShouldUpdateEmployee() {
        // Arrange
        Employee updatedDetails = new Employee("John Updated", "john@test.com", "Engineering", "Muscle Gain", 175.0, 185.0, 20);
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(testEmployee));
        when(employeeRepository.save(testEmployee)).thenReturn(testEmployee);

        // Act
        Employee result = employeeService.updateEmployee(1L, updatedDetails);

        // Assert
        assertEquals("John Updated", result.getName());
        assertEquals("Muscle Gain", result.getFitnessGoal());
        verify(employeeRepository).findById(1L);
        verify(employeeRepository).save(testEmployee);
    }

    @Test
    void deleteEmployee_WhenEmployeeExists_ShouldDeleteEmployee() {
        // Arrange
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(testEmployee));

        // Act
        employeeService.deleteEmployee(1L);

        // Assert
        verify(employeeRepository).findById(1L);
        verify(employeeRepository).delete(testEmployee);
    }

    @Test
    void deleteEmployee_WhenEmployeeNotExists_ShouldThrowException() {
        // Arrange
        when(employeeRepository.findById(1L)).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            employeeService.deleteEmployee(1L);
        });

        assertTrue(exception.getMessage().contains("not found"));
        verify(employeeRepository).findById(1L);
        verify(employeeRepository, never()).delete(any());
    }
}