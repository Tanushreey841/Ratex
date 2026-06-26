package com.ratex.dto.response;

import com.ratex.enums.AlgorithmType;
import com.ratex.enums.SimulationStatus;
import com.ratex.enums.TrafficType;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SimulationResponse {

    private Long Id;

    private String simulationName;

    private TrafficType trafficType;

    private AlgorithmType algorithmType;

    private SimulationStatus status;

    private Integer concurrentUsers;

    private Integer totalRequests;

    private Integer requestRate;

    private Integer durationSeconds;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

}