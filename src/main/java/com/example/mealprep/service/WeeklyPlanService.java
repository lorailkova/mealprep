package com.example.mealprep.service;

import com.example.mealprep.model.User;
import com.example.mealprep.model.WeeklyPlan;
import com.example.mealprep.repository.UserRepository;
import com.example.mealprep.repository.WeeklyPlanRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WeeklyPlanService {
    private final WeeklyPlanRepository weeklyPlanRepository;
    private final UserRepository userRepository;

    public WeeklyPlanService(WeeklyPlanRepository weeklyPlanRepository, UserRepository userRepository) {
        this.weeklyPlanRepository = weeklyPlanRepository;
        this.userRepository = userRepository;
    }

    public WeeklyPlan createWeeklyPlan(Long userId, WeeklyPlan plan){
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        plan.setUser(user);
        return weeklyPlanRepository.save(plan);
    }

    public List<WeeklyPlan> getPlansForUser(Long userId){
        return weeklyPlanRepository.findByUserId(userId);
    }

    public void deletePlan(Long planId){
        weeklyPlanRepository.deleteById(planId);
    }
}
