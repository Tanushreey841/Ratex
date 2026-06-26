package com.ratex.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PerformanceResponse {

    private Double averageLatency;

    private Double throughput;

    private Double cpuUsage;

    private Double memoryUsage;

    private Double successRate;

    private Double fairnessIndex;

}