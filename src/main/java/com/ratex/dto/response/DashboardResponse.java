package com.ratex.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DashboardResponse {

    private Long totalRequests;

    private Long allowedRequests;

    private Long blockedRequests;

    private Long activeUsers;

    private Integer activeSimulations;

    private Double cpuUsage;

    private Double memoryUsage;

    private Double averageLatency;

    private Double throughput;

    private String currentAlgorithm;

    private String systemStatus;

}