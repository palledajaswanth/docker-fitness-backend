package com.fitness.tracker.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "employees")
public class Employee {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    @Column(nullable = false)
    private String name;
    
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Column(nullable = false, unique = true)
    private String email;
    
    @NotBlank(message = "Department is required")
    @Column(nullable = false)
    private String department;
    
    @NotBlank(message = "Fitness goal is required")
    @Column(name = "fitness_goal", nullable = false)
    private String fitnessGoal;
    
    @DecimalMin(value = "0.0", message = "Current weight must be positive")
    @Column(name = "current_weight", nullable = false)
    private Double currentWeight;
    
    @DecimalMin(value = "0.0", message = "Target weight must be positive")
    @Column(name = "target_weight", nullable = false)
    private Double targetWeight;
    
    @Min(value = 0, message = "Workouts completed cannot be negative")
    @Column(name = "workouts_completed", nullable = false)
    private Integer workoutsCompleted = 0;
    
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
    
    // Default constructor
    public Employee() {}
    
    // Constructor
    public Employee(String name, String email, String department, String fitnessGoal, 
                   Double currentWeight, Double targetWeight, Integer workoutsCompleted) {
        this.name = name;
        this.email = email;
        this.department = department;
        this.fitnessGoal = fitnessGoal;
        this.currentWeight = currentWeight;
        this.targetWeight = targetWeight;
        this.workoutsCompleted = workoutsCompleted != null ? workoutsCompleted : 0;
    }
    
    // Getters and Setters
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
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getDepartment() {
        return department;
    }
    
    public void setDepartment(String department) {
        this.department = department;
    }
    
    public String getFitnessGoal() {
        return fitnessGoal;
    }
    
    public void setFitnessGoal(String fitnessGoal) {
        this.fitnessGoal = fitnessGoal;
    }
    
    public Double getCurrentWeight() {
        return currentWeight;
    }
    
    public void setCurrentWeight(Double currentWeight) {
        this.currentWeight = currentWeight;
    }
    
    public Double getTargetWeight() {
        return targetWeight;
    }
    
    public void setTargetWeight(Double targetWeight) {
        this.targetWeight = targetWeight;
    }
    
    public Integer getWorkoutsCompleted() {
        return workoutsCompleted;
    }
    
    public void setWorkoutsCompleted(Integer workoutsCompleted) {
        this.workoutsCompleted = workoutsCompleted;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", department='" + department + '\'' +
                ", fitnessGoal='" + fitnessGoal + '\'' +
                ", currentWeight=" + currentWeight +
                ", targetWeight=" + targetWeight +
                ", workoutsCompleted=" + workoutsCompleted +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}