package com.ratex.entity;

import com.ratex.entity.base.BaseEntity;
import com.ratex.enums.AlgorithmType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "algorithm_results")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AlgorithmResult extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AlgorithmType algorithmType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "experiment_id")
    private Experiment experiment;

    @Column(nullable = false)
    private Double throughput;

    @Column(nullable = false)
    private Double averageLatency;

    @Column(nullable = false)
    private Double maxLatency;

    @Column(nullable = false)
    private Double minLatency;

    @Column(nullable = false)
    private Double cpuUsage;

    @Column(nullable = false)
    private Double memoryUsage;

    @Column(nullable = false)
    private Integer totalRequests;

    @Column(nullable = false)
    private Integer allowedRequests;

    @Column(nullable = false)
    private Integer blockedRequests;

    @Column(nullable = false)
    private Double successRate;

    @Column(nullable = false)
    private Double fairnessIndex;



    public void onCreate() {
        createdAt = LocalDateTime.now();
    }
}