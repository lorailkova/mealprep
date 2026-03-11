package com.example.mealprep.dto;

import com.example.mealprep.model.MealType;
import lombok.Data;

@Data
public class MealAssignmentDTO {
    private Long id;
    private String dayOfWeek;   // ex: "MONDAY"
    private MealType type;      // ENUM
    private Long recipeId;      // връзка към рецептата
    private String recipeName;  // име на рецептата
    private Long weeklyPlanId;  // по-ясно отколкото planId
}