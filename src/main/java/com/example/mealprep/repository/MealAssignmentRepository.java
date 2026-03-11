package com.example.mealprep.repository;

import com.example.mealprep.model.MealAssignment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.DayOfWeek;
import java.util.List;

public interface MealAssignmentRepository extends JpaRepository<MealAssignment,Long> {
    List<MealAssignment> findByWeeklyPlanId(Long weeklyPlanId);
    List<MealAssignment> findByDayOfWeekAndWeeklyPlanId(DayOfWeek day, Long weeklyPlanId);
}
