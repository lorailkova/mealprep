package com.example.mealprep.controller;

import com.example.mealprep.dto.DTOMapper;
import com.example.mealprep.dto.WeeklyPlanDTO;
import com.example.mealprep.model.WeeklyPlan;
import com.example.mealprep.service.WeeklyPlanService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/weekly-plans" )
public class WeeklyPlanController {

    private final WeeklyPlanService weeklyPlanService;

    public WeeklyPlanController(WeeklyPlanService weeklyPlanService){
        this.weeklyPlanService = weeklyPlanService;
    }

    @PostMapping("/user/{userId}")
    public ResponseEntity<WeeklyPlanDTO> createPlan(
            @PathVariable Long userId,
            @RequestBody WeeklyPlanDTO dto
    ) {
        WeeklyPlan plan = new WeeklyPlan();
        plan.setStartDate(dto.getStartDate());

        WeeklyPlan created = weeklyPlanService.createWeeklyPlan(userId, plan);
        return ResponseEntity.ok(DTOMapper.toWeeklyPlanDTO(created));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<WeeklyPlanDTO>> getPlansForUser(@PathVariable Long userId) {
        List<WeeklyPlanDTO> dtos = weeklyPlanService.getPlansForUser(userId)
                .stream()
                .map(DTOMapper::toWeeklyPlanDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @DeleteMapping("/{planId}")
    public ResponseEntity<Void> deletePlan(@PathVariable Long planId){
        weeklyPlanService.deletePlan(planId);
        return ResponseEntity.noContent().build();
    }
}