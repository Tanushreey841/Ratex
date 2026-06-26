package com.ratex.dto.response;

import com.ratex.enums.AlgorithmType;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExperimentResponse {

    private Long Id;

    private String experimentName;

    private String description;

    private AlgorithmType algorithmType;

    private Double throughput;

    private Double averageLatency;

    private Double cpuUsage;

    private Double memoryUsage;

    private Double successRate;

    private LocalDateTime createdAt;

}