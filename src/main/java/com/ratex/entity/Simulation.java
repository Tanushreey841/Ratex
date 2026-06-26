package com.ratex.entity;

import com.ratex.entity.base.BaseEntity;
import com.ratex.enums.AlgorithmType;
import com.ratex.enums.SimulationStatus;
import com.ratex.enums.TrafficType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "simulations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Simulation extends BaseEntity {


    @Column(nullable = false, length = 100)
    private String simulationName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TrafficType trafficType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AlgorithmType algorithmType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SimulationStatus status;

    @Column(nullable = false)
    private Integer totalRequests;

    @Column(nullable = false)
    private Integer concurrentUsers;

    @Column(nullable = false)
    private Integer durationSeconds;

    @Column(nullable = false)
    private Integer requestRate;

    private LocalDateTime startTime;

    private LocalDateTime endTime;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    private User user;


    public void onCreate() {
        createdAt = LocalDateTime.now();
        if (status == null) {
            status = SimulationStatus.CREATED;
        }
    }
}