package com.example.mealprep.service;

import com.example.mealprep.model.MealAssignment;
import com.example.mealprep.model.MealType;
import com.example.mealprep.model.Recipe;
import com.example.mealprep.model.WeeklyPlan;
import com.example.mealprep.repository.MealAssignmentRepository;
import com.example.mealprep.repository.RecipeRepository;
import com.example.mealprep.repository.WeeklyPlanRepository;

import java.time.DayOfWeek;
import java.util.List;

public class MealAssignmentService {
    private final MealAssignmentRepository mealAssignmentRepository;
    private final WeeklyPlanRepository weeklyPlanRepository;
    private final RecipeRepository recipeRepository;


    public MealAssignmentService(MealAssignmentRepository mealAssignmentRepository, WeeklyPlanRepository weeklyPlanRepository, RecipeRepository recipeRepository) {
        this.mealAssignmentRepository = mealAssignmentRepository;
        this.weeklyPlanRepository = weeklyPlanRepository;
        this.recipeRepository = recipeRepository;
    }

    public MealAssignment addMeal(Long weeklyPlanId, Long recipeId, DayOfWeek day, MealType type){
        WeeklyPlan plan = weeklyPlanRepository.findById(weeklyPlanId)
                .orElseThrow(()->new RuntimeException("Weekly Plan not found."));
        Recipe recipe = recipeRepository.findById(recipeId)
                .orElseThrow(()->new RuntimeException("Recipe Not Found"));

        MealAssignment meal =  new MealAssignment();
        meal.setWeeklyPlan(plan);
        meal.setRecipe(recipe);
        meal.setDayOfWeek(day);
        meal.setMealType(type);

        plan.getMealAssignments().add(meal);
        return mealAssignmentRepository.save(meal);
    }

    public List<MealAssignment> getMealsForPlan(Long weeklyPlanId){
        return mealAssignmentRepository.findByWeeklyPlanId(weeklyPlanId);
    }

    public void deleteMeal(Long mealId){
        mealAssignmentRepository.deleteById(mealId);
    }

}
