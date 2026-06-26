package com.ratex.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MetricsResponse {

    private Double cpuUsage;

    private Double memoryUsage;

    private Double jvmHeapUsage;

    private Double systemLoad;

    private Integer activeThreads;

    private Long totalRequests;

    private Long blockedRequests;

    private Double requestsPerSecond;

}