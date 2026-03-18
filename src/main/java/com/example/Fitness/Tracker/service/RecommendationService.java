package com.example.Fitness.Tracker.service;
import com.example.Fitness.Tracker.Model.Recommendations;
import com.example.Fitness.Tracker.Model.Users;
import com.example.Fitness.Tracker.dto.RecommendationDto;
import com.example.Fitness.Tracker.dto.RecommendationResponse;
import com.example.Fitness.Tracker.repository.ActivityRepository;
import com.example.Fitness.Tracker.repository.RecommendationRepository;
import com.example.Fitness.Tracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.User;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecommendationService {
    private final RecommendationRepository recommendationRepository;
    private final UserRepository userRepository;
    private final ActivityRepository activityRepository;
    public  RecommendationResponse generate(RecommendationDto recommendationDto) {
        Recommendations savedRecommendations = recommendationRepository.save(DtoToRecommendation(recommendationDto));
        return recommendationToDto(savedRecommendations);
    }
    private Recommendations DtoToRecommendation(RecommendationDto recommendationDto){
        Recommendations recommendations = Recommendations.builder()
                .improvements(recommendationDto.getImprovements())
                .safety(recommendationDto.getSafety())
                .recommendation(recommendationDto.getRecommendation())
                .suggestions(recommendationDto.getSuggestions())
                .users(userRepository.findById(recommendationDto.getUserId()).orElseThrow(() -> new RuntimeException("UserId not found")))
                .activity(activityRepository.findById(recommendationDto.getActivityId()).orElseThrow(() -> new RuntimeException("ActivityId not found")))
                .build();
        return  recommendations;
    }
    private RecommendationResponse recommendationToDto(Recommendations recommendations){
        RecommendationResponse recommendationResponse = RecommendationResponse.builder()
                .recommendation(recommendations.getRecommendation())
                .activityId(recommendations.getActivity().getId())
                .userId(recommendations.getUsers().getId())
                .improvements(recommendations.getImprovements())
                .safety(recommendations.getSafety())
                .suggestions(recommendations.getSuggestions())
                .build();
        return recommendationResponse;
     }

    public List<RecommendationResponse> getUserRecomm(String id) {
        Users users = userRepository.findById(id).orElseThrow(()->new RuntimeException("User not found"));
        List<Recommendations> recommendations =   users.getRecommendations();
        List<RecommendationResponse> recommendationResponses = recommendations.stream()
                .map(recommendations1 -> recommendationToDto(recommendations1))
                .toList();
            return recommendationResponses;
    }
}
