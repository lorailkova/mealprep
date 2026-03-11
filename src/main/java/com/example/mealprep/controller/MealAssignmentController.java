package com.example.mealprep.controller;

import com.example.mealprep.dto.DTOMapper;
import com.example.mealprep.dto.MealAssignmentDTO;
import com.example.mealprep.model.MealAssignment;
import com.example.mealprep.model.MealType;
import com.example.mealprep.service.MealAssignmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.DayOfWeek;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/meals")
public class MealAssignmentController {

    private final MealAssignmentService mealAssignmentService;

    public MealAssignmentController(MealAssignmentService mealAssignmentService) {
        this.mealAssignmentService = mealAssignmentService;
    }

    @PostMapping("/plan/{planId}/recipe/{recipeId}")
    public ResponseEntity<MealAssignmentDTO> addMeal(
            @PathVariable Long planId,
            @PathVariable Long recipeId,
            @RequestParam DayOfWeek day,
            @RequestParam MealType type
    ){
        MealAssignment meal = mealAssignmentService.addMeal(planId, recipeId, day, type);
        return ResponseEntity.ok(DTOMapper.toMealAssignmentDTO(meal));
    }

    @GetMapping("/plan/{planId}")
    public ResponseEntity<List<MealAssignmentDTO>> getMealsForPlan(@PathVariable Long planId){
        List<MealAssignmentDTO> dtos = mealAssignmentService.getMealsForPlan(planId)
                .stream()
                .map(DTOMapper::toMealAssignmentDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @DeleteMapping("/{mealId}")
    public ResponseEntity<Void> deleteMeal(@PathVariable Long mealId){
        mealAssignmentService.deleteMeal(mealId);
        return ResponseEntity.noContent().build();
    }
}