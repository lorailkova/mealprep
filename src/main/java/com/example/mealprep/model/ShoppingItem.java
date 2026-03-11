package com.example.mealprep.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class ShoppingItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Double quantity;
    private String unit;
    private boolean purchased = false;

    @ManyToOne
    private WeeklyPlan weeklyPlan;
}
