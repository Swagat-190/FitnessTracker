package com.example.Fitness.Tracker.controller;

import com.example.Fitness.Tracker.dto.ActivityDto;
import com.example.Fitness.Tracker.dto.ActivityResponse;
import com.example.Fitness.Tracker.service.ActivityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user/activity")
@RequiredArgsConstructor
public class ActivityController {
    private final ActivityService activityService;
    @PostMapping("/add")
    public ResponseEntity<ActivityResponse> addActivity(@RequestBody ActivityDto activityDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(activityService.add(activityDto));
    }
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/get")
    public ResponseEntity<List<ActivityResponse>> getActivity(){
        return ResponseEntity.status(HttpStatus.FOUND).body(activityService.get());
    }
    @GetMapping("/get/{id}")
    public ResponseEntity<List<ActivityResponse>> getActivityById(@PathVariable String id){
        return ResponseEntity.status(HttpStatus.FOUND).body(activityService.getById(id));
    }
}
