package com.example.Fitness.Tracker.controller;

import com.example.Fitness.Tracker.Model.Recommendations;
import com.example.Fitness.Tracker.dto.RecommendationDto;
import com.example.Fitness.Tracker.dto.RecommendationResponse;
import com.example.Fitness.Tracker.service.RecommendationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recommendation")
@RequiredArgsConstructor
public class RecommendationController {
    private final RecommendationService recommendationService;
    @PostMapping("/generate")
    public ResponseEntity<RecommendationResponse> generateRecommendation(@RequestBody RecommendationDto recommendationDto){
     return ResponseEntity.status(HttpStatus.CREATED).body(recommendationService.generate(recommendationDto));
    }
    @GetMapping("/user/{id}")
    public ResponseEntity<List<RecommendationResponse>> getUserRecommendation(@PathVariable String id){
        return ResponseEntity.status(HttpStatus.FOUND).body(recommendationService.getUserRecomm(id));
    }
}
