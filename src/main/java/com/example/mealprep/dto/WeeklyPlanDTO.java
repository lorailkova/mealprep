package com.example.mealprep.dto;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class WeeklyPlanDTO {
    private Long id;
    private LocalDate startDate; // съответства на модела
    private String userId;       // ID на потребителя
    private List<MealAssignmentDTO> mealAssignments;
}