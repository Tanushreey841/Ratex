package com.ratex.dto.request;

import com.ratex.enums.AlgorithmType;
import com.ratex.enums.TrafficType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SimulationRequest {

    @NotBlank
    private String simulationName;

    @NotNull
    private TrafficType trafficType;

    @NotNull
    private AlgorithmType algorithmType;

    @Min(1)
    private Integer concurrentUsers;

    @Min(1)
    private Integer totalRequests;

    @Min(1)
    private Integer requestRate;

    @Min(1)
    private Integer durationSeconds;

}