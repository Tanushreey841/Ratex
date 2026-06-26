package com.ratex.dto.response;

import com.ratex.enums.AlgorithmType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AlgorithmResponse {

    private AlgorithmType algorithmType;

    private Double throughput;

    private Double averageLatency;

    private Double cpuUsage;

    private Double memoryUsage;

    private Integer allowedRequests;

    private Integer blockedRequests;

    private Double successRate;

}