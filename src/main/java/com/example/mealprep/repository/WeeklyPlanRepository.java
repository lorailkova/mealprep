package com.example.mealprep.repository;

import com.example.mealprep.model.WeeklyPlan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WeeklyPlanRepository extends JpaRepository<WeeklyPlan,Long> {
    List<WeeklyPlan> findByUserId (Long userId);
}
