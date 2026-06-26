package com.ratex.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SystemHealthResponse {

    private Double cpuUsage;

    private Double memoryUsage;

    private Double jvmHeapUsage;

    private Double responseTime;

    private Double systemLoad;

    private Long totalRequests;

    private Long blockedRequests;

    private String healthStatus;

    private String currentAlgorithm;

}