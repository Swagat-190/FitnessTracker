package com.example.Fitness.Tracker.repository;

import com.example.Fitness.Tracker.Model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<Users,String> {
    Users findByEmail(String email);
}
