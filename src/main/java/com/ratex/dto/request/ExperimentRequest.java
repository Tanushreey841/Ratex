package com.ratex.dto.request;

import com.ratex.enums.AlgorithmType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExperimentRequest {

    @NotBlank(message = "Experiment name is required")
    private String experimentName;

    private String description;

    @NotNull(message = "Algorithm type is required")
    private AlgorithmType algorithmType;

    @NotNull(message = "Simulation ID is required")
    private Long simulationId;

    @NotNull(message = "User ID is required")
    private Long userId;

}