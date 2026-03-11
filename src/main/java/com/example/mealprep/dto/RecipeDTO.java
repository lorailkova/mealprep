package com.example.mealprep.dto;

import com.example.mealprep.model.MealType;
import lombok.Data;

import java.util.List;

@Data
public class RecipeDTO {
    private Long id;
    private String name;
    private MealType mealType;
    private String description;
    private String instructions;
    private List<String> ingredients;
}
