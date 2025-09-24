package com.fitness.tracker.repository;

import com.fitness.tracker.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    
    Optional<Employee> findByEmail(String email);
    
    List<Employee> findByDepartment(String department);
    
    List<Employee> findByFitnessGoal(String fitnessGoal);
    
    @Query("SELECT e FROM Employee e WHERE e.workoutsCompleted >= :minWorkouts")
    List<Employee> findByWorkoutsCompletedGreaterThanEqual(@Param("minWorkouts") Integer minWorkouts);
    
    @Query("SELECT e FROM Employee e WHERE e.currentWeight = e.targetWeight")
    List<Employee> findGoalAchievers();
    
    @Query("SELECT COUNT(e) FROM Employee e WHERE e.workoutsCompleted > 10")
    long countActiveUsers();
    
    @Query("SELECT AVG(e.workoutsCompleted) FROM Employee e")
    Double getAverageWorkouts();
    
    boolean existsByEmail(String email);
    
    @Query("SELECT e FROM Employee e WHERE " +
           "LOWER(e.name) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(e.email) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(e.department) LIKE LOWER(CONCAT('%', :search, '%'))")
    List<Employee> searchEmployees(@Param("search") String search);
}