package com.example.mealprep.controller;

import com.example.mealprep.dto.DTOMapper;
import com.example.mealprep.dto.RecipeDTO;
import com.example.mealprep.model.MealType;
import com.example.mealprep.model.Recipe;
import com.example.mealprep.service.RecipeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/recipes")
public class RecipeController {
    private final RecipeService recipeService;

    public RecipeController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    @PostMapping
    public RecipeDTO createRecipe(@RequestBody RecipeDTO recipeDTO){
        Recipe recipe = DTOMapper.toRecipe(recipeDTO);
        Recipe created = recipeService.createRecipe(recipe);
        return DTOMapper.toRecipeDTO(created);
    }

    @GetMapping
    public List<RecipeDTO> getRecipesByType(@RequestParam MealType type){
        List<Recipe> recipes = recipeService.getRecipesByMealType(type);
        return recipes.stream()
                .map(DTOMapper::toRecipeDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/search")
    public List<RecipeDTO> searchRecipes(@RequestParam String keyword){
        List<Recipe> recipes = recipeService.searchRecipes(keyword);
        return recipes.stream()
                .map(DTOMapper::toRecipeDTO)
                .collect(Collectors.toList());
    }

    @DeleteMapping("/{id}")
    public void deleteRecipe(@PathVariable Long id){
        recipeService.deleteRecipe(id);
    }
}