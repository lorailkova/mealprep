package com.example.mealprep.dto;

import com.example.mealprep.model.*;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class DTOMapper {

    public static UserDTO toUserDTO(User user){
        if(user == null) return null;
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        if(user.getWeeklyPlans() != null){
            dto.setWeeklyPlans(user.getWeeklyPlans()
                    .stream()
                    .map(DTOMapper::toWeeklyPlanDTO)
                    .collect(Collectors.toList()));
        }
        return dto;
    }

    public static User toUser(UserDTO dto){
        if(dto == null) return null;
        User user = new User();
        user.setId(dto.getId());
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        return user;
    }

    public static WeeklyPlanDTO toWeeklyPlanDTO(WeeklyPlan plan){
        WeeklyPlanDTO dto = new WeeklyPlanDTO();
        dto.setId(plan.getId());
        dto.setUserId(plan.getUser() != null ? String.valueOf(plan.getUser().getId()) : null);
        dto.setStartDate(plan.getStartDate());
        if(plan.getMealAssignments() != null){
            dto.setMealAssignments(
                    plan.getMealAssignments()
                            .stream()
                            .map(DTOMapper::toMealAssignmentDTO)
                            .collect(Collectors.toList())
            );
        }
        return dto;
    }

    public static WeeklyPlan toWeeklyPlan(WeeklyPlanDTO dto){
        if(dto == null) return null;
        WeeklyPlan plan = new WeeklyPlan();
        plan.setId(dto.getId());
        plan.setStartDate(dto.getStartDate());
        return plan;
    }

    public static MealAssignmentDTO toMealAssignmentDTO(MealAssignment meal){
        MealAssignmentDTO dto = new MealAssignmentDTO();
        dto.setId(meal.getId());
        dto.setRecipeName(meal.getRecipe()!= null ? meal.getRecipe().getName() : null);
        dto.setDayOfWeek(String.valueOf(meal.getDayOfWeek()));
        dto.setType(meal.getMealType() != null ? MealType.valueOf(meal.getMealType().name()) : null);
        return dto;
    }

    public static MealAssignment toMealAssignment(MealAssignmentDTO dto){
        if(dto == null) return null;
        MealAssignment meal = new MealAssignment();
        meal.setId(dto.getId());
        meal.setDayOfWeek(DayOfWeek.valueOf(dto.getDayOfWeek()));
        meal.setMealType(dto.getType());
        return meal;
    }

    public static RecipeDTO toRecipeDTO(Recipe recipe){
        if(recipe == null) return null;
        RecipeDTO dto = new RecipeDTO();
        dto.setId(recipe.getId());
        dto.setName(recipe.getName());
        dto.setMealType(recipe.getMealType());
        dto.setIngredients(recipe.getIngredients().stream()
                .map(Ingredient::getName)
                .collect(Collectors.toList()));
        dto.setInstructions(recipe.getInstructions());
        return dto;
    }

    public static Recipe toRecipe(RecipeDTO dto){
        if(dto == null) return null;
        Recipe recipe = new Recipe();
        recipe.setId(dto.getId());
        recipe.setName(dto.getName());
        recipe.setMealType(dto.getMealType());
        if(dto.getIngredients() != null && !dto.getIngredients().isEmpty()){
            List<Ingredient> ingredients = dto.getIngredients().stream()
                    .map(name -> {
                        Ingredient ingredient = new Ingredient();
                        ingredient.setName(name);
                        return ingredient;
                    })
                    .collect(Collectors.toList());
            recipe.setIngredients(ingredients);
        } else {
            recipe.setIngredients(new ArrayList<>());
        }
        recipe.setInstructions(dto.getInstructions());
        return recipe;   
    }
}