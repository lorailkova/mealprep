package com.example.mealprep.dto;

import lombok.Data;

import java.util.List;

@Data
public class UserDTO {
    private Long id;
    private String username;
    private String email;
    private String password;
    private List<WeeklyPlanDTO> weeklyPlans;
}
