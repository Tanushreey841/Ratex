package com.ratex.entity;

import com.ratex.entity.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "system_metrics")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SystemMetric extends BaseEntity {



    @Column(nullable = false)
    private Double cpuUsage;

    @Column(nullable = false)
    private Double memoryUsage;

    @Column(nullable = false)
    private Double jvmHeapUsage;

    @Column(nullable = false)
    private Double systemLoad;

    @Column(nullable = false)
    private Integer activeThreads;

    @Column(nullable = false)
    private Double averageResponseTime;

    @Column(nullable = false)
    private Double requestsPerSecond;

    @Column(nullable = false)
    private Integer activeConnections;

    @Column(nullable =false)
    private Long totalRequests;

    @Column(nullable = false)
    private Long blockedRequests;

    @Column(nullable = false)
    private LocalDateTime recordedAt;

    @PrePersist
    public void onCreate() {
        recordedAt = LocalDateTime.now();
    }
}