package com.ratex.dto.request;

import com.ratex.enums.AlgorithmType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SettingsRequest {

    private AlgorithmType defaultAlgorithm;

    private Integer defaultRateLimit;

    private Integer tokenBucketCapacity;

    private Integer tokenRefillRate;

    private Integer slidingWindowSize;

    private Boolean adaptiveModeEnabled;

    private Boolean loggingEnabled;

    private Boolean websocketEnabled;

    private Boolean alertEnabled;

}