package com.fitness.tracker.service;

import com.fitness.tracker.model.Employee;
import com.fitness.tracker.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EmployeeService {
    
    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Transactional(readOnly = true)
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }
    
    @Transactional(readOnly = true)
    public Optional<Employee> getEmployeeById(Long id) {
        return employeeRepository.findById(id);
    }
    
    @Transactional(readOnly = true)
    public Optional<Employee> getEmployeeByEmail(String email) {
        return employeeRepository.findByEmail(email);
    }
    
    @Transactional(readOnly = true)
    public List<Employee> getEmployeesByDepartment(String department) {
        return employeeRepository.findByDepartment(department);
    }
    
    @Transactional(readOnly = true)
    public List<Employee> getEmployeesByFitnessGoal(String fitnessGoal) {
        return employeeRepository.findByFitnessGoal(fitnessGoal);
    }
    
    @Transactional(readOnly = true)
    public List<Employee> searchEmployees(String search) {
        return employeeRepository.searchEmployees(search);
    }
    
    public Employee createEmployee(Employee employee) {
        if (employeeRepository.existsByEmail(employee.getEmail())) {
            throw new RuntimeException("Employee with email " + employee.getEmail() + " already exists");
        }
        return employeeRepository.save(employee);
    }
    
    public Employee updateEmployee(Long id, Employee employeeDetails) {
        Employee employee = employeeRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Employee not found with id " + id));
        
        // Check if email is being changed and if new email already exists
        if (!employee.getEmail().equals(employeeDetails.getEmail()) && 
            employeeRepository.existsByEmail(employeeDetails.getEmail())) {
            throw new RuntimeException("Employee with email " + employeeDetails.getEmail() + " already exists");
        }
        
        employee.setName(employeeDetails.getName());
        employee.setEmail(employeeDetails.getEmail());
        employee.setDepartment(employeeDetails.getDepartment());
        employee.setFitnessGoal(employeeDetails.getFitnessGoal());
        employee.setCurrentWeight(employeeDetails.getCurrentWeight());
        employee.setTargetWeight(employeeDetails.getTargetWeight());
        employee.setWorkoutsCompleted(employeeDetails.getWorkoutsCompleted());
        
        return employeeRepository.save(employee);
    }
    
    public void deleteEmployee(Long id) {
        Employee employee = employeeRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Employee not found with id " + id));
        employeeRepository.delete(employee);
    }
    
    @Transactional(readOnly = true)
    public long getTotalEmployees() {
        return employeeRepository.count();
    }
    
    @Transactional(readOnly = true)
    public Double getAverageWorkouts() {
        return employeeRepository.getAverageWorkouts();
    }
    
    @Transactional(readOnly = true)
    public List<Employee> getGoalAchievers() {
        return employeeRepository.findGoalAchievers();
    }
    
    @Transactional(readOnly = true)
    public long getActiveUsersCount() {
        return employeeRepository.countActiveUsers();
    }
    
    @Transactional(readOnly = true)
    public List<Employee> getActiveEmployees(int minWorkouts) {
        return employeeRepository.findByWorkoutsCompletedGreaterThanEqual(minWorkouts);
    }
}