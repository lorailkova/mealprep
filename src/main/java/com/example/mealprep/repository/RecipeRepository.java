package com.example.mealprep.repository;

import com.example.mealprep.model.MealType;
import com.example.mealprep.model.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RecipeRepository extends JpaRepository<Recipe,Long> {
    List<Recipe> findByNameContainingIgnoreCase(String name);
    List<Recipe> findByMealType(MealType mealType);
}
