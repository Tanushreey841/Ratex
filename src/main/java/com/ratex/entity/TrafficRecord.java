package com.ratex.entity;

import com.ratex.enums.TrafficType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "traffic_records")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TrafficRecord {



    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TrafficType trafficType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "simulation_id")
    private Simulation simulation;

    @Column(nullable = false)
    private Integer concurrentUsers;

    @Column(nullable = false)
    private Integer requestsGenerated;

    @Column(nullable = false)
    private Integer successfulRequests;

    @Column(nullable = false)
    private Integer blockedRequests;

    @Column(nullable = false)
    private Integer failedRequests;

    @Column(nullable = false)
    private Double throughput;

    @Column(nullable = false)
    private Double averageLatency;

    @Column(nullable = false)
    private Double errorRate;

    @Column(nullable = false)
    private LocalDateTime recordedAt;

    @PrePersist
    public void onCreate() {
        recordedAt = LocalDateTime.now();
    }
}