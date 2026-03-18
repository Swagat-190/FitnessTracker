package com.example.Fitness.Tracker.dto;

import com.example.Fitness.Tracker.Model.ActivityType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ActivityResponse {
    private String id;
    private Integer duration;
    private Integer caloriesBurn;
    private ActivityType activityType;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Map<String,Object> additionalMetrices;
    private String userId;
}
