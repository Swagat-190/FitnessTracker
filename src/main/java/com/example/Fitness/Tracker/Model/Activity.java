package com.example.Fitness.Tracker.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcType;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.springframework.boot.jackson.autoconfigure.JacksonProperties;

import java.sql.SQLType;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Activity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private Integer duration;
    private Integer caloriesBurn;
    @Enumerated(EnumType.STRING)
    private ActivityType activityType;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "JSON")
    private Map<String,Object> additionalMetrices;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "users_id",nullable = false,foreignKey = @ForeignKey(name = "fk_users_activities"))
    @JsonIgnore
    private Users users;
    @OneToMany(mappedBy = "activity",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Recommendations> recommendationsList = new ArrayList<>();
}
