package com.example.mealprep.service;

import com.example.mealprep.model.MealType;
import com.example.mealprep.model.Recipe;
import com.example.mealprep.repository.RecipeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecipeService {
    private final RecipeRepository recipeRepository;

    public RecipeService(RecipeRepository recipeRepository) {
        this.recipeRepository = recipeRepository;
    }

    public Recipe createRecipe(Recipe recipe){
        return recipeRepository.save(recipe);
    }

    public List<Recipe> getRecipesByMealType(MealType type){
        return recipeRepository.findByMealType(type);
    }

    public List<Recipe> searchRecipes(String keyword){
        return recipeRepository.findByNameContainingIgnoreCase(keyword);
    }

    public void deleteRecipe(Long id){
        recipeRepository.deleteById(id);
    }
}
