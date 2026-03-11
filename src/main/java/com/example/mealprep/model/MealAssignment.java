package com.example.mealprep.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.DayOfWeek;

@Entity
@Data
public class MealAssignment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private DayOfWeek dayOfWeek;

    @Enumerated(EnumType.STRING)
    private MealType mealType; //BREAKFAST, LUNCH, DINNER

    @ManyToOne
    private Recipe recipe;

    @ManyToOne
    private WeeklyPlan weeklyPlan;
}
