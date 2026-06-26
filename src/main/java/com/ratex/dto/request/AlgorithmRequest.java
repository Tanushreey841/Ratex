package com.ratex.dto.request;

import com.ratex.enums.AlgorithmType;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AlgorithmRequest {

    @NotNull(message = "Algorithm type is required")
    private AlgorithmType algorithmType;

}