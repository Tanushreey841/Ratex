package com.ratex.dto.request;

import com.ratex.enums.TrafficType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TrafficRequest {

    @NotNull
    private TrafficType trafficType;

    @Min(1)
    private Integer concurrentUsers;

    @Min(1)
    private Integer requestRate;

    @Min(1)
    private Integer durationSeconds;

}