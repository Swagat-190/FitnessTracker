package com.example.Fitness.Tracker.repository;

import com.example.Fitness.Tracker.Model.Activity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ActivityRepository extends JpaRepository<Activity,String> {
    List<Activity> findByUsers_Id(String userId);

}
