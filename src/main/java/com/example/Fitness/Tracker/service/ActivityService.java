package com.example.Fitness.Tracker.service;

import com.example.Fitness.Tracker.Model.Activity;
import com.example.Fitness.Tracker.dto.ActivityDto;
import com.example.Fitness.Tracker.dto.ActivityResponse;
import com.example.Fitness.Tracker.repository.ActivityRepository;
import com.example.Fitness.Tracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ActivityService {
    private final ActivityRepository activityRepository;
    private final UserRepository userRepository;
    public  ActivityResponse add(ActivityDto activityDto) {
        Activity savedActivity = activityRepository.save(dtoToActivity(activityDto));
        return activityToDto(savedActivity);

    }
    private Activity dtoToActivity(ActivityDto activityDto){
     Activity activity = Activity.builder()
             .users(userRepository.findById(activityDto.getUserId()).orElseThrow(() -> new RuntimeException("User Not Found")))
             .activityType(activityDto.getActivityType())
             .additionalMetrices(activityDto.getAdditionalMetrices())
             .caloriesBurn(activityDto.getCaloriesBurn())
             .endTime(activityDto.getEndTime())
             .duration(activityDto.getDuration())
             .startTime(activityDto.getStartTime())
             .build();
     return  activity;
    }
    private ActivityResponse activityToDto(Activity activity){
        ActivityResponse activityResponse = ActivityResponse.builder()
                .activityType(activity.getActivityType())
                .id(activity.getId())
                .endTime(activity.getEndTime())
                .caloriesBurn(activity.getCaloriesBurn())
                .duration(activity.getDuration())
                .startTime(activity.getStartTime())
                .additionalMetrices(activity.getAdditionalMetrices())
                .userId(activity.getUsers().getId())
                .build();
        return activityResponse;
    }

    public  List<ActivityResponse> get() {
        List<Activity> activities =  activityRepository.findAll();
        List<ActivityResponse> activityResponses = activities.stream()
                .map(activity -> activityToDto(activity))
                .toList();
        return activityResponses;
    }

    public  List<ActivityResponse> getById(String id) {
       List<Activity> activities =  activityRepository.findByUsers_Id(id);
       if(activities.isEmpty()){
           throw new RuntimeException("Activity is empty");
       }
       List<ActivityResponse> activityResponses = activities.stream()
               .map(activity -> activityToDto(activity))
               .toList();
       return activityResponses;
    }
}
