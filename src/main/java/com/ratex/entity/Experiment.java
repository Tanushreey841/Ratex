package com.ratex.entity;

import com.ratex.entity.base.BaseEntity;
import com.ratex.enums.AlgorithmType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "experiments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Experiment  extends BaseEntity {



    @Column(nullable = false, length = 150)
    private String experimentName;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AlgorithmType algorithmType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "simulation_id")
    private Simulation simulation;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    private User user;

    @Column(nullable = false)
    private Double averageLatency;

    @Column(nullable = false)
    private Double throughput;

    @Column(nullable = false)
    private Double cpuUsage;

    @Column(nullable = false)
    private Double memoryUsage;

    @Column(nullable = false)
    private Double successRate;



    public void onCreate() {
        createdAt = LocalDateTime.now();
    }
}